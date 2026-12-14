# Padrões de projeto do RangoJá

Para cada padrão: o problema que ele resolve, as classes participantes (com caminho no código), o diagrama de classes e a alternativa descartada.

## E1: padrões criacionais

### Singleton

**Problema:**

O RF03 pede duas coisas que precisam ser únicas na plataforma inteira, as configurações globais (taxa de serviço, raio máximo de entrega e taxa de atendimento por telefone) e o gerador dos números de pedido. Antes do padrão o número PED-000001 estava escrito na mão dentro da `Main`, e isso funcionava enquanto existia um pedido só. Como o RangoJá recebe pedido por aplicativo, balcão e telefone e tudo cai na mesma fila da cozinha, se cada canal tivesse o seu próprio contador dois pedidos diferentes iam sair com o mesmo número. Com a configuração acontece a mesma coisa, porque se cada parte do código cria a sua cópia o app pode cobrar uma taxa e o telefone outra sem ninguém perceber.

O Singleton resolve isso garantindo que a classe tenha uma única instância e que todo o sistema use essa mesma instância. Por muito tempo ele foi tratado no mercado brasileiro como uma solução muito boa, numa época de servidores mais fracos em que cada pedaço do código abria a sua própria conexão com o banco em vez de chamar um pool único, e por isso ele aparece bastante nos sistemas legados e continua aparecendo nos novos. Só que economizar recurso é uma consequência, o motivo do padrão existir é controlar o acesso a um recurso compartilhado, que no nosso caso é o contador de pedidos e a configuração.

**Classes participantes:**

- `ConfiguracaoPlataforma`, em `src/br/udesc/ceavi/ppr/rangoja/config/ConfiguracaoPlataforma.java`, guarda a taxa de serviço, o raio máximo e a taxa de atendimento por telefone, todos somente leitura.
- `GeradorIdPedido`, em `src/br/udesc/ceavi/ppr/rangoja/config/GeradorIdPedido.java`, mantém o contador único e devolve o próximo número no formato PED-000001.
- `Main`, em `src/br/udesc/ceavi/ppr/rangoja/Main.java`, é o único lugar que chama `getInstance()` e passa os objetos adiante.

**Diagrama:**

![Diagrama de classes do Singleton](diagramas/singleton.png)

O diagrama foi redesenhado na v0.7 a partir do código atual, com apoio de IA. Os atributos e métodos sublinhados são os estáticos, que pertencem à classe e não ao objeto. A `Main` é a única que depende de `getInstance()`; as seis classes da fileira do meio só guardam a referência que recebem no construtor.

**Alternativa descartada:**

Para entender o padrão eu usei a IA para pensar em quais classes o RF03 precisava e fui no Refactoring Guru ver o problema que o Singleton resolve. Depois assisti uma aula do Renato Augusto que usa uma classe `Logger` como exemplo, e foi ali que caiu a ficha. No código original o cliente fazia `new Logger()` e passava o caminho do arquivo de log a cada chamada, e quando ele criou duas variáveis e olhou a memória com `var_dump` cada uma apareceu com um id diferente, ou seja eram duas instâncias separadas escrevendo no mesmo arquivo.

A correção seguiu alguns passos. O caminho do arquivo passou a ser definido dentro do construtor, o que impede quem chama o `Logger` de mudar esse caminho, o construtor virou privado e foi criado um método estático `getInstance()` que só cria o objeto se ele ainda não existe. Na hora o código do cliente parou de compilar no `new Logger()`, porque o construtor privado não deixa mais ninguém de fora criar o objeto, e trocando para `Logger::getInstance()` as duas variáveis passaram a mostrar o mesmo id na memória. O controle deixa de ser de cada instância e passa a ser da própria classe.

No RangoJá a alternativa descartada é justamente o código sem padrão, em que cada canal de venda teria o seu contador e criaria a sua própria configuração com `new`, gerando números repetidos e taxas diferentes.

A gente também descartou o jeito de criar a instância só na primeira chamada, que é o do exemplo do `Logger`, com um `if` verificando se o objeto já existe. Em Java esse `if` sem proteção deixa duas threads passarem por ele ao mesmo tempo e criarem duas instâncias. Por isso usamos a inicialização ansiosa (`private static final INSTANCIA = new ...`), em que a própria JVM cria o objeto uma única vez quando a classe é carregada, e o enunciado aceita essa forma como thread-safe.

**Riscos do Singleton e como evitamos a dependência escondida:**

O Singleton é um padrão polêmico e a aula do Renato mostra bem os dois riscos principais.

O primeiro é a concorrência. Mesmo com uma instância só, se duas threads chamam o mesmo método ao mesmo tempo o problema volta, porque as duas mexem no mesmo dado juntas. No `GeradorIdPedido` isso significaria duas threads lendo o mesmo valor do contador e devolvendo o mesmo número, então além da inicialização ansiosa o método `proximoId()` é `synchronized`, e só uma thread por vez consegue pegar o próximo número. A `ConfiguracaoPlataforma` não precisa disso porque os campos são `final` e ninguém altera os valores depois de criados.

O segundo é o teste. Uma classe que chama `getInstance()` lá dentro fica presa ao objeto real, e não tem como colocar um mock no lugar. O estado também sobrevive entre um teste e outro, então o contador continua de onde parou e o resultado depende da ordem em que os testes rodam.

A dependência escondida é quando uma classe usa o Singleton sem deixar isso visível no construtor ou nos parâmetros, e quem lê o código não sabe que ela depende de um objeto global. Para evitar isso só a `Main` chama `getInstance()`, uma única vez, e passa o resultado adiante. Com o Factory Method pronto, cada fábrica de pedido recebe o `GeradorIdPedido` pelo construtor e a `PedidoTelefoneFactory` recebe também a `ConfiguracaoPlataforma`, de onde tira a taxa de atendimento. O `Cliente` não sabe que existe um gerador, ele só entrega a fábrica e recebe o pedido já numerado. Assim a dependência aparece na assinatura de quem usa, e num teste dá para passar outro valor sem mexer no Singleton.

### Factory Method

**Problema:**

O RF04 pede que o sistema crie pedidos diferentes conforme o canal de venda. O RangoJá tem quatro canais: balcão, delivery, aplicativo e telefone. Cada canal tem suas próprias regras — o presencial não aceita entregador nem cobra taxa, o delivery usa o endereço do cliente como endereço de entrega, o app registra um código de rastreamento e o telefone cobra a taxa de atendimento. Antes do padrão, a classe `Cliente` criava o `Pedido` diretamente com `new Pedido(...)`, o que significava que toda essa lógica de canal ou ficaria espalhada em `if/else` dentro do `Cliente` ou seria empurrada para quem chama o método. As duas opções violam o princípio de responsabilidade única e tornam difícil adicionar um novo canal sem mexer em código existente.

Para entender o que era necessário, revisamos o capítulo do livro *Design Patterns* (GoF) e o Refactoring Guru. O Factory Method resolve o problema tirando da classe cliente a responsabilidade de decidir qual objeto concreto criar. Em vez de chamar `new` diretamente, o cliente fala com uma interface de criação e cada implementação dessa interface sabe como montar o objeto certo para o seu contexto.

A primeira decisão foi transformar `Pedido` em classe abstrata. Ela passa a concentrar tudo que é comum a qualquer pedido — atributos `protected` (numero, cliente, restaurante, entregador, itens, subtotal, status, canal), `adicionarItem()` e `calcularSubtotal()` — e as subclasses herdam esse comportamento sem precisar reescrever. `PedidoPresencial`, `PedidoDelivery`, `PedidoApp` e `PedidoTelefone` estendem `Pedido` e cada uma adiciona só o que é específico do seu canal.

As regras de cada canal ficam em métodos que a subclasse sobrescreve: `getTaxaCanal()`, `permiteEntrega()` e `getDetalhesCanal()`. O balcão devolve `false` em `permiteEntrega()`, e o `Entregador.aceitarEntrega()` recusa o pedido. O telefone devolve a taxa de atendimento em `getTaxaCanal()`, e o `calcularTotal()` da classe abstrata soma essa taxa sem saber de qual canal ela veio. Por isso quem usa os pedidos (a `DemonstracaoE1` e o `MenuConsole`) trata qualquer pedido como `Pedido`, sem cast para a subclasse e sem `if` perguntando o canal.

A segunda decisão foi criar a interface `PedidoFactory` com o método `criarPedido(cliente, restaurante)`. Essa interface é o contrato que diz "qualquer criador de pedido precisa saber fazer isso". Cada canal tem a sua factory concreta (`PedidoPresencialFactory`, `PedidoDeliveryFactory`, `PedidoAppFactory`, `PedidoTelefoneFactory`) que implementa esse contrato e instancia a subclasse correta. A fábrica também aplica a regra de criação do canal: pega o próximo número no `GeradorIdPedido` que recebeu pelo construtor, gera o rastreamento no app e busca a taxa de atendimento na `ConfiguracaoPlataforma` no telefone. O `Cliente.fazerPedido()` deixou de chamar `new` e passou a receber uma `PedidoFactory` por parâmetro, delegando a criação para ela. Com isso, adicionar um novo canal no futuro significa criar uma nova factory e uma nova subclasse, sem tocar em `Cliente` nem em `Pedido`.

**Classes participantes:**

- `Pedido` (produto abstrato), em `src/br/udesc/ceavi/ppr/rangoja/model/Pedido.java` — define a interface comum e o comportamento compartilhado de todos os pedidos.
- `PedidoPresencial`, `PedidoDelivery`, `PedidoApp`, `PedidoTelefone` (produtos concretos), em `src/br/udesc/ceavi/ppr/rangoja/model/` — cada um implementa as regras do seu canal.
- `PedidoFactory` (creator abstrato), em `src/br/udesc/ceavi/ppr/rangoja/factory/PedidoFactory.java` — interface com o método `criarPedido()`.
- `PedidoPresencialFactory`, `PedidoDeliveryFactory`, `PedidoAppFactory`, `PedidoTelefoneFactory` (creators concretos), em `src/br/udesc/ceavi/ppr/rangoja/factory/` — cada um instancia a subclasse de `Pedido` correspondente ao seu canal.
- `Cliente`, em `src/br/udesc/ceavi/ppr/rangoja/model/Cliente.java` — recebe uma `PedidoFactory` em `fazerPedido()` e delega a criação sem saber qual subclasse será instanciada.

**Diagrama:**

![Diagrama de classes do Factory Method](diagramas/factory_method.png)

O diagrama foi esboçado no UMLet pela equipe e redesenhado na v0.7 a partir do código atual, com apoio de IA, mantendo as classes e ligações definidas pela equipe. Os Singletons que os criadores recebem aparecem só como atributos (`gerador` e `config`), porque essas ligações já estão no diagrama do Singleton.

**Alternativa descartada:**

A alternativa mais óbvia seria manter `Pedido` como classe concreta e colocar um `switch` no `Cliente.fazerPedido()` para decidir qual configuração aplicar conforme o canal. Essa abordagem até funciona com quatro canais, mas a cada novo canal o `switch` cresce, o `Cliente` precisa ser alterado e qualquer erro nessa alteração pode quebrar os canais que já funcionavam. O Open/Closed Principle diz que uma classe deve estar aberta para extensão e fechada para modificação, e o `switch` vai na direção contrária.

Também consideramos manter o `Cliente` criando o `Pedido` diretamente e passando o canal como parâmetro do tipo `String` ou enum. O problema é que a lógica específica de cada canal (endereço obrigatório no delivery, rastreamento no app) ainda precisaria estar em algum lugar, e esse lugar acabaria sendo o `Cliente` ou uma série de `if/else` espalhada pelo código. Com o Factory Method cada canal cuida da própria criação, e o `Cliente` não precisa saber nada sobre isso.

### Abstract Factory

**Problema:**

O RF05 pede que o RangoJá permita o pagamento dos pedidos por diferentes provedores. Cada provedor possui três componentes que precisam trabalhar em conjunto: o processador de pagamento, o gerador de comprovante e o validador antifraude. Se cada componente fosse criado separadamente, seria possível processar um pagamento pelo PagFacil e tentar emitir um comprovante pelo BancoDoVale, por exemplo.

O Abstract Factory resolve esse problema agrupando a criação dos componentes em uma única fábrica para cada provedor. Dessa forma, ao escolher uma fábrica, escolhemos toda a família de produtos. Na implementação, utilizamos os prefixos PAGFACIL- e BANCODOVALE- para identificar as transações de cada provedor. Os geradores de comprovantes verificam esses prefixos para evitar a emissão de comprovantes incompatíveis.

Também foram definidas regras simuladas de antifraude. O PagFacil aceita pagamentos com valores positivos de até R$ 500,00, enquanto o BancoDoVale aceita valores positivos de até R$ 1.000,00.

O ServicoPagamento recebe a fábrica pelo construtor, seguindo o exemplo de composição apresentado nos slides da Aula 03 e na Lista 2. O serviço não precisa conhecer as classes concretas dos provedores, pois trabalha apenas com as interfaces.



**Classes participantes:**

- `PagamentoFactory` (fábrica abstrata), em `src/br/udesc/ceavi/ppr/rangoja/pagamento/PagamentoFactory.java`: define os três métodos de criação dos produtos.
- `PagFacilFactory` e `BancoDoValeFactory` (fábricas concretas), em `src/br/udesc/ceavi/ppr/rangoja/pagamento/PagFacilFactory.java` e `BancoDoValeFactory.java`: criam os componentes de seus respectivos provedores.
- `ProcessadorPagamento` (produto abstrato), em `src/br/udesc/ceavi/ppr/rangoja/pagamento/ProcessadorPagamento.java`: define o contrato para processar um pagamento.
- `GeradorComprovante` (produto abstrato), em `src/br/udesc/ceavi/ppr/rangoja/pagamento/GeradorComprovante.java`: define o contrato para gerar o comprovante.
- `ValidadorAntifraude` (produto abstrato), em `src/br/udesc/ceavi/ppr/rangoja/pagamento/ValidadorAntifraude.java`: define o contrato para validar o pagamento.
- `ProcessadorPagFacil` e `ProcessadorBancoDoVale` (produtos concretos), em `src/br/udesc/ceavi/ppr/rangoja/pagamento/`: geram os códigos de transação de cada provedor.
- `ComprovantePagFacil` e `ComprovanteBancoDoVale` (produtos concretos), em `src/br/udesc/ceavi/ppr/rangoja/pagamento/`: verificam a compatibilidade da transação e geram os comprovantes.
- `AntifraudePagFacil` e `AntifraudeBancoDoVale` (produtos concretos), em `src/br/udesc/ceavi/ppr/rangoja/pagamento/`: implementam as regras de validação de cada provedor.
- `ServicoPagamento` (cliente do padrão), em `src/br/udesc/ceavi/ppr/rangoja/pagamento/ServicoPagamento.java`: recebe a fábrica pelo construtor, valida o pagamento, processa a transação e gera o comprovante.


**Diagrama:**

![Diagrama de classes do Abstract Factory](diagramas/abstract_factory.png)

O diagrama foi elaborado no UMLet com apoio de IA e redesenhado na v0.7 no mesmo formato dos outros, mantendo as classes, interfaces e relacionamentos da implementação. Nas classes concretas, os parâmetros aparecem como `(...)`; a assinatura completa está na interface correspondente. Os pequenos arcos nas linhas de «cria» marcam cruzamentos, e não ligações.

**Alternativa descartada:**

Uma alternativa seria utilizar if/else ou switch dentro do ServicoPagamento para escolher individualmente o processador, o comprovante e o antifraude de acordo com o provedor selecionado. O problema dessa abordagem é que, ao adicionar um novo provedor, seria necessário modificar a classe responsável pelo pagamento. Além disso, a escolha dos três componentes poderia ficar espalhada pelo código, permitindo combinações incompatíveis.

Com o Abstract Factory, podemos adicionar uma nova família de produtos criando outra fábrica concreta e seus respectivos componentes, sem precisar modificar o ServicoPagamento. Caso seja necessário adicionar um novo tipo de produto, todas as fábricas concretas precisarão ser modificadas.

Foram realizados testes de pagamento utilizando os dois provedores. Um pagamento de R$ 750,00 foi recusado pelo PagFacil e aprovado pelo BancoDoVale, demonstrando que o mesmo ServicoPagamento consegue trabalhar com diferentes regras sem modificar sua implementação.

A implementação foi desenvolvida com base nos exemplos apresentados nos slides da Aula 03 e na Lista 2, com apoio de IA para a geração do código e da documentação.

## Diagrama de classes geral

![Diagrama de classes geral do RangoJá, com uma cor por padrão](diagramas/diagrama_geral_por_padroes.png)

Esse diagrama junta os três da E1 numa visão só, e cada padrão aparece com uma cor, como mostra a legenda. Azul é o Singleton, verde o Factory Method e laranja o Abstract Factory, roxo é o pacote `console` (roteiro de demonstração e menu) e o cinza fica para o domínio e a `Main`. Os getters e setters e os métodos auxiliares de leitura do menu ficaram de fora para o diagrama caber na página. Pelo mesmo motivo, algumas ligações aparecem só nos atributos, sem seta própria: as referências aos Singletons guardadas pelo menu, pela demonstração e pelas fábricas de pedido (estão no diagrama do Singleton), a criação das fábricas pela `Main` (descrita na nota ao lado dela) e o uso de `Restaurante`, `Cliente`, `Pedido` e `ServicoPagamento` pelo `MenuConsole`. Ele foi redesenhado na v0.7 a partir do código atual, com apoio de IA; a versão sem cores fica em [`diagramas/diagrama_geral.png`](diagramas/diagrama_geral.png).

Os pontos de ligação entre os padrões ficam visíveis aqui. A `Main` é a única classe que chama `getInstance()` e funciona como ponto de composição: cria as fábricas de pedido e de pagamento e entrega tudo ao `MenuConsole` ou à `DemonstracaoE1`. As fábricas de pedido recebem o `GeradorIdPedido` (e a de telefone também a `ConfiguracaoPlataforma`) pelo construtor, e o `ServicoPagamento` recebe uma `PagamentoFactory` sem conhecer o provedor concreto.
