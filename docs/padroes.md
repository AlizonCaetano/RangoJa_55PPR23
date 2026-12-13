# Padrões de projeto do RangoJá

Para cada padrão: o problema que ele resolve, as classes participantes (com caminho no código), o diagrama de classes e a alternativa descartada.

## E1: padrões criacionais

### Singleton

**Problema:**

O RF03 pede duas coisas que precisam ser únicas na plataforma inteira, as configurações globais (taxa de serviço, raio máximo de entrega e taxa de atendimento por telefone) e o gerador dos números de pedido. Antes do padrão o número PED-000001 estava escrito na mão dentro da `Main`, e isso funcionava enquanto existia um pedido só. Como o RangoJá recebe pedido por aplicativo, balcão e telefone e tudo cai na mesma fila da cozinha, se cada canal tivesse o seu próprio contador dois pedidos diferentes iam sair com o mesmo número. Com a configuração acontece a mesma coisa, porque se cada parte do código cria a sua cópia o app pode cobrar uma taxa e o telefone outra sem ninguém perceber.

O Singleton resolve isso garantindo que a classe tenha uma única instância e que todo o sistema use essa mesma instância. Por muito tempo ele foi tratado no mercado brasileiro como uma solução muito boa, numa época de servidores mais fracos em que cada pedaço do código abria a sua própria conexão com o banco em vez de chamar um pool único, e por isso ele aparece bastante nos sistemas legados e continua aparecendo nos novos. Só que economizar recurso é uma consequência, o motivo do padrão existir é controlar o acesso a um recurso compartilhado, que no nosso caso é o contador de pedidos e a configuração.

**Classes participantes:**

- `ConfiguracaoPlataforma`, em `src/br/udesc/ceavi/ppr/rangoja/ConfiguracaoPlataforma.java`, guarda a taxa de serviço, o raio máximo e a taxa de atendimento por telefone, todos somente leitura.
- `GeradorIdPedido`, em `src/br/udesc/ceavi/ppr/rangoja/GeradorIdPedido.java`, mantém o contador único e devolve o próximo número no formato PED-000001.
- `Main`, em `src/br/udesc/ceavi/ppr/rangoja/Main.java`, é o único lugar que chama `getInstance()` e passa os objetos adiante.

**Diagrama:**

![Diagrama de classes do Singleton](diagramas/singleton.png)

Eu desenhei esse diagrama primeiro no UMLet, mandei para a IA e ela redesenhou nesse formato, mantendo as mesmas classes e ligações. O arquivo editável está em `docs/diagramas/singleton.uxf` e abre direto no UMLet. Os atributos e métodos sublinhados são os estáticos, que pertencem à classe e não ao objeto.

**Alternativa descartada:**

Para entender o padrão eu usei a IA para pensar em quais classes o RF03 precisava e fui no Refactoring Guru ver o problema que o Singleton resolve. Depois assisti uma aula do Renato Augusto que usa uma classe `Logger` como exemplo, e foi ali que caiu a ficha. No código original o cliente fazia `new Logger()` e passava o caminho do arquivo de log a cada chamada, e quando ele criou duas variáveis e olhou a memória com `var_dump` cada uma apareceu com um id diferente, ou seja eram duas instâncias separadas escrevendo no mesmo arquivo.

A correção seguiu alguns passos. O caminho do arquivo passou a ser definido dentro do construtor, o que impede quem chama o `Logger` de mudar esse caminho, o construtor virou privado e foi criado um método estático `getInstance()` que só cria o objeto se ele ainda não existe. Na hora o código do cliente parou de compilar no `new Logger()`, porque o construtor privado não deixa mais ninguém de fora criar o objeto, e trocando para `Logger::getInstance()` as duas variáveis passaram a mostrar o mesmo id na memória. O controle deixa de ser de cada instância e passa a ser da própria classe.

No RangoJá a alternativa descartada é justamente o código sem padrão, em que cada canal de venda teria o seu contador e criaria a sua própria configuração com `new`, gerando números repetidos e taxas diferentes.

A gente também descartou o jeito de criar a instância só na primeira chamada, que é o do exemplo do `Logger`, com um `if` verificando se o objeto já existe. Em Java esse `if` sem proteção deixa duas threads passarem por ele ao mesmo tempo e criarem duas instâncias. Por isso usamos a inicialização ansiosa (`private static final INSTANCIA = new ...`), em que a própria JVM cria o objeto uma única vez quando a classe é carregada, e o enunciado aceita essa forma como thread-safe.

**Riscos do Singleton e como evitamos a dependência escondida:**

O Singleton é um padrão polêmico e a aula do Renato mostra bem os dois riscos principais.

O primeiro é a concorrência. Mesmo com uma instância só, se duas threads chamam o mesmo método ao mesmo tempo o problema volta, porque as duas mexem no mesmo dado juntas. No `GeradorIdPedido` isso significaria duas threads lendo o mesmo valor do contador e devolvendo o mesmo número, então além da inicialização ansiosa o método `proximoId()` é `synchronized`, e só uma thread por vez consegue pegar o próximo número. A `ConfiguracaoPlataforma` não precisa disso porque os campos são `final` e ninguém altera os valores depois de criados.

O segundo é o teste. Uma classe que chama `getInstance()` lá dentro fica presa ao objeto real, e não tem como colocar um mock no lugar. O estado também sobrevive entre um teste e outro, então o contador continua de onde parou e o resultado depende da ordem em que os testes rodam.

A dependência escondida é quando uma classe usa o Singleton sem deixar isso visível no construtor ou nos parâmetros, e quem lê o código não sabe que ela depende de um objeto global. Para evitar isso só a `Main` chama `getInstance()`, uma única vez, e passa o resultado adiante. O `Cliente` recebe o número do pedido por parâmetro e não sabe que existe um gerador, e quando os criadores do Factory Method entrarem eles vão receber os dois objetos pelo construtor. Assim a dependência aparece na assinatura de quem usa, e num teste dá para passar outro valor sem mexer no Singleton.

### Factory Method

**Problema:**

**Classes participantes:**

**Diagrama:**

**Alternativa descartada:**

### Abstract Factory

**Problema:**

**Classes participantes:**

**Diagrama:**

**Alternativa descartada:**

## Diagrama de classes geral
