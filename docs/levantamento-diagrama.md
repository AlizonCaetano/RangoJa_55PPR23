# Levantamento para o diagrama de classes geral

Base para os diagramas de classes do projeto. Tudo aqui foi tirado do código da v0.7 e conferido com `javap -p`.

Convenções usadas nas tabelas:

- Visibilidade: `+` público, `-` privado, `#` protegido, `~` pacote.
- Membros estáticos aparecem marcados com **(static)** e nos diagramas ficam sublinhados.
- Métodos abstratos aparecem marcados com **(abstract)** e nos diagramas ficam em itálico.
- Construtores aparecem com o nome da classe, sem tipo de retorno.

Pacote raiz: `br.udesc.ceavi.ppr.rangoja`. Nas tabelas abaixo os pacotes aparecem relativos a ele.

## 1. Classes e interfaces

### Pacote raiz

#### Main

| Membro | Assinatura |
|---|---|
| Método | `+ main(args: String[]): void` **(static)** |

### config (Singleton)

#### ConfiguracaoPlataforma

| Membro | Assinatura |
|---|---|
| Atributo | `- INSTANCIA: ConfiguracaoPlataforma` **(static, final)** |
| Atributo | `- taxaServico: BigDecimal` (final) |
| Atributo | `- raioMaximoKm: BigDecimal` (final) |
| Atributo | `- taxaAtendimentoTelefone: BigDecimal` (final) |
| Construtor | `- ConfiguracaoPlataforma()` |
| Método | `+ getInstance(): ConfiguracaoPlataforma` **(static)** |
| Método | `+ getTaxaServico(): BigDecimal` |
| Método | `+ getRaioMaximoKm(): BigDecimal` |
| Método | `+ getTaxaAtendimentoTelefone(): BigDecimal` |

#### GeradorIdPedido

| Membro | Assinatura |
|---|---|
| Atributo | `- INSTANCIA: GeradorIdPedido` **(static, final)** |
| Atributo | `- contador: int` |
| Construtor | `- GeradorIdPedido()` |
| Método | `+ getInstance(): GeradorIdPedido` **(static)** |
| Método | `+ proximoId(): String` {synchronized} |

### console

#### DemonstracaoE1

| Membro | Assinatura |
|---|---|
| Atributo | `~ REAL: NumberFormat` **(static, final)** |
| Atributo | `- config: ConfiguracaoPlataforma` (final) |
| Atributo | `- gerador: GeradorIdPedido` (final) |
| Atributo | `- configUnica: boolean` (final) |
| Atributo | `- geradorUnico: boolean` (final) |
| Construtor | `+ DemonstracaoE1(config: ConfiguracaoPlataforma, gerador: GeradorIdPedido, configUnica: boolean, geradorUnico: boolean)` |
| Método | `~ criarRestaurante(): Restaurante` **(static)** |
| Método | `~ criarCliente(): Cliente` **(static)** |
| Método | `+ executar(): void` |

#### MenuConsole

| Membro | Assinatura |
|---|---|
| Atributo | `- config: ConfiguracaoPlataforma` (final) |
| Atributo | `- gerador: GeradorIdPedido` (final) |
| Atributo | `- configUnica: boolean` (final) |
| Atributo | `- geradorUnico: boolean` (final) |
| Atributo | `- canais: Map<String, PedidoFactory>` (final) |
| Atributo | `- provedores: Map<String, PagamentoFactory>` (final) |
| Atributo | `- opcoes: Map<String, Opcao>` (final) |
| Atributo | `- restaurantes: List<Restaurante>` (final) |
| Atributo | `- restaurante: Restaurante` (o restaurante selecionado) |
| Atributo | `- cliente: Cliente` (final) |
| Atributo | `- pedidos: List<Pedido>` (final) |
| Atributo | `- entrada: Scanner` (final) |
| Atributo | `- totalEntregadores: int` |
| Atributo | `- executando: boolean` |
| Construtor | `+ MenuConsole(config: ConfiguracaoPlataforma, gerador: GeradorIdPedido, configUnica: boolean, geradorUnico: boolean, canais: Map<String, PedidoFactory>, provedores: Map<String, PagamentoFactory>)` |
| Método | `+ executar(): void` |
| Método | `- cadastrarRestaurante(): void` |
| Método | `- trocarRestaurante(): void` |
| Método | `- verCardapio(): void` |
| Método | `- cadastrarItem(): void` |
| Método | `- criarPedido(): void` |
| Método | `- listarPedidos(): void` |
| Método | `- atribuirEntregador(): void` |
| Método | `- pagarPedido(): void` |
| Método | `- mostrarConfiguracoes(): void` |
| Método | `- rodarDemonstracao(): void` |
| Método | `- escolherPedido(): Pedido` |
| Método | `- escolher<T>(titulo: String, descricoes: List<String>, valores: List<T>): T` |
| Método | `- descreverPedido(pedido: Pedido): String` |
| Método | `- ler(rotulo: String): String` |
| Método | `- lerObrigatorio(rotulo: String): String` |
| Método | `- lerInteiro(rotulo: String): int` |
| Método | `- lerPreco(rotulo: String): BigDecimal` |

#### MenuConsole.Opcao (record privado, interno ao MenuConsole)

| Membro | Assinatura |
|---|---|
| Atributo | `- descricao: String` (final) |
| Atributo | `- acao: Runnable` (final) |
| Método | `+ descricao(): String` |
| Método | `+ acao(): Runnable` |

Ele é um detalhe de implementação do menu. No diagrama geral pode ficar de fora, ou aparecer como classe interna do `MenuConsole`.

### factory (Factory Method)

#### «interface» PedidoFactory

| Membro | Assinatura |
|---|---|
| Método | `+ criarPedido(cliente: Cliente, restaurante: Restaurante): Pedido` **(abstract)** |

#### PedidoPresencialFactory

| Membro | Assinatura |
|---|---|
| Atributo | `- gerador: GeradorIdPedido` (final) |
| Atributo | `- mesa: String` (final) |
| Construtor | `+ PedidoPresencialFactory(gerador: GeradorIdPedido, mesa: String)` |
| Método | `+ criarPedido(cliente: Cliente, restaurante: Restaurante): Pedido` |

#### PedidoDeliveryFactory

| Membro | Assinatura |
|---|---|
| Atributo | `- gerador: GeradorIdPedido` (final) |
| Construtor | `+ PedidoDeliveryFactory(gerador: GeradorIdPedido)` |
| Método | `+ criarPedido(cliente: Cliente, restaurante: Restaurante): Pedido` |

#### PedidoAppFactory

| Membro | Assinatura |
|---|---|
| Atributo | `- gerador: GeradorIdPedido` (final) |
| Construtor | `+ PedidoAppFactory(gerador: GeradorIdPedido)` |
| Método | `+ criarPedido(cliente: Cliente, restaurante: Restaurante): Pedido` |

#### PedidoTelefoneFactory

| Membro | Assinatura |
|---|---|
| Atributo | `- gerador: GeradorIdPedido` (final) |
| Atributo | `- config: ConfiguracaoPlataforma` (final) |
| Construtor | `+ PedidoTelefoneFactory(gerador: GeradorIdPedido, config: ConfiguracaoPlataforma)` |
| Método | `+ criarPedido(cliente: Cliente, restaurante: Restaurante): Pedido` |

### model (domínio)

#### Cliente

| Membro | Assinatura |
|---|---|
| Atributo | `- id: String` |
| Atributo | `- nome: String` |
| Atributo | `- telefone: String` |
| Atributo | `- endereco: String` |
| Construtor | `+ Cliente(id: String, nome: String, telefone: String, endereco: String)` |
| Método | `+ fazerPedido(factory: PedidoFactory, restaurante: Restaurante): Pedido` |
| Métodos | getters e setters dos 4 atributos |

#### Restaurante

| Membro | Assinatura |
|---|---|
| Atributo | `- id: String` |
| Atributo | `- nome: String` |
| Atributo | `- endereco: String` |
| Atributo | `- cardapio: List<ItemCardapio>` |
| Construtor | `+ Restaurante(id: String, nome: String, endereco: String)` |
| Método | `+ adicionarItem(item: ItemCardapio): void` |
| Métodos | getters e setters dos 4 atributos (inclusive `setCardapio(cardapio: List<ItemCardapio>)`) |

#### ItemCardapio

| Membro | Assinatura |
|---|---|
| Atributo | `- nome: String` |
| Atributo | `- descricao: String` |
| Atributo | `- preco: BigDecimal` |
| Atributo | `- categoria: String` |
| Atributo | `- tempoPreparoMin: int` |
| Construtor | `+ ItemCardapio(nome: String, descricao: String, preco: BigDecimal, categoria: String, tempoPreparoMin: int)` |
| Métodos | getters e setters dos 5 atributos |

#### Entregador

| Membro | Assinatura |
|---|---|
| Atributo | `- id: String` |
| Atributo | `- nome: String` |
| Atributo | `- veiculo: String` |
| Atributo | `- disponivel: boolean` |
| Construtor | `+ Entregador(id: String, nome: String, veiculo: String, disponivel: boolean)` |
| Método | `+ aceitarEntrega(pedido: Pedido): void` (lança `IllegalStateException` se `!pedido.permiteEntrega()`) |
| Métodos | getters (`isDisponivel()` para o boolean) e setters dos 4 atributos |

#### «abstract» Pedido

| Membro | Assinatura |
|---|---|
| Atributo | `# numero: String` |
| Atributo | `# cliente: Cliente` |
| Atributo | `# restaurante: Restaurante` |
| Atributo | `# entregador: Entregador` |
| Atributo | `# itens: List<ItemCardapio>` |
| Atributo | `# subtotal: BigDecimal` |
| Atributo | `# status: String` |
| Atributo | `# canal: String` |
| Construtor | `+ Pedido(numero: String, cliente: Cliente, restaurante: Restaurante, canal: String)` |
| Método | `+ adicionarItem(item: ItemCardapio): void` |
| Método | `+ calcularSubtotal(): BigDecimal` |
| Método | `+ calcularTotal(): BigDecimal` |
| Método | `+ getTaxaCanal(): BigDecimal` (padrão: zero) |
| Método | `+ permiteEntrega(): boolean` (padrão: true) |
| Método | `+ getDetalhesCanal(): String` **(abstract)** |
| Métodos | getters dos 8 atributos; `setEntregador(entregador: Entregador)` e `setStatus(status: String)` |

#### PedidoPresencial

| Membro | Assinatura |
|---|---|
| Atributo | `- mesa: String` |
| Construtor | `+ PedidoPresencial(numero: String, cliente: Cliente, restaurante: Restaurante, mesa: String)` |
| Método | `+ confirmar(): void` |
| Método | `+ permiteEntrega(): boolean` (sobrescreve, devolve false) |
| Método | `+ getDetalhesCanal(): String` |
| Métodos | `getMesa()` e `setMesa(m: String)` |

#### PedidoDelivery

| Membro | Assinatura |
|---|---|
| Atributo | `- enderecoEntrega: String` |
| Atributo | `- taxaEntrega: BigDecimal` |
| Construtor | `+ PedidoDelivery(numero: String, cliente: Cliente, restaurante: Restaurante, enderecoEntrega: String)` |
| Método | `+ getTaxaCanal(): BigDecimal` (sobrescreve, devolve `taxaEntrega`) |
| Método | `+ getDetalhesCanal(): String` |
| Métodos | getters e setters de `enderecoEntrega` e `taxaEntrega` |

#### PedidoApp

| Membro | Assinatura |
|---|---|
| Atributo | `- codigoRastreamento: String` |
| Construtor | `+ PedidoApp(numero: String, cliente: Cliente, restaurante: Restaurante)` |
| Método | `+ gerarRastreamento(): String` |
| Método | `+ getDetalhesCanal(): String` |
| Método | `+ getCodigoRastreamento(): String` |

#### PedidoTelefone

| Membro | Assinatura |
|---|---|
| Atributo | `- taxaAtendimento: BigDecimal` |
| Construtor | `+ PedidoTelefone(numero: String, cliente: Cliente, restaurante: Restaurante, taxaAtendimento: BigDecimal)` |
| Método | `+ getTaxaCanal(): BigDecimal` (sobrescreve, devolve `taxaAtendimento`) |
| Método | `+ getDetalhesCanal(): String` |
| Método | `+ getTaxaAtendimento(): BigDecimal` |

### pagamento (Abstract Factory)

#### «interface» PagamentoFactory

| Membro | Assinatura |
|---|---|
| Método | `+ criarProcessador(): ProcessadorPagamento` **(abstract)** |
| Método | `+ criarComprovante(): GeradorComprovante` **(abstract)** |
| Método | `+ criarAntifraude(): ValidadorAntifraude` **(abstract)** |

#### PagFacilFactory e BancoDoValeFactory

Sem atributos. As duas têm os mesmos três métodos:

| Membro | Assinatura |
|---|---|
| Método | `+ criarProcessador(): ProcessadorPagamento` |
| Método | `+ criarComprovante(): GeradorComprovante` |
| Método | `+ criarAntifraude(): ValidadorAntifraude` |

#### «interface» ProcessadorPagamento

| Membro | Assinatura |
|---|---|
| Método | `+ processar(numeroPedido: String, valor: BigDecimal): String` **(abstract)** |

#### «interface» GeradorComprovante

| Membro | Assinatura |
|---|---|
| Método | `+ gerar(numeroPedido: String, valor: BigDecimal, codigoTransacao: String): String` **(abstract)** |

#### «interface» ValidadorAntifraude

| Membro | Assinatura |
|---|---|
| Método | `+ validar(numeroPedido: String, valor: BigDecimal): boolean` **(abstract)** |

#### Produtos concretos

Nenhum deles tem atributos. Cada um implementa um único método.

| Classe | Método | Regra |
|---|---|---|
| ProcessadorPagFacil | `+ processar(numeroPedido: String, valor: BigDecimal): String` | devolve `PAGFACIL-` + número |
| ProcessadorBancoDoVale | `+ processar(numeroPedido: String, valor: BigDecimal): String` | devolve `BANCODOVALE-` + número |
| ComprovantePagFacil | `+ gerar(numeroPedido: String, valor: BigDecimal, codigoTransacao: String): String` | recusa transação sem prefixo `PAGFACIL-` |
| ComprovanteBancoDoVale | `+ gerar(numeroPedido: String, valor: BigDecimal, codigoTransacao: String): String` | recusa transação sem prefixo `BANCODOVALE-` |
| AntifraudePagFacil | `+ validar(numeroPedido: String, valor: BigDecimal): boolean` | aceita valor maior que zero e até R$ 500,00 |
| AntifraudeBancoDoVale | `+ validar(numeroPedido: String, valor: BigDecimal): boolean` | aceita valor maior que zero e até R$ 1.000,00 |

#### ServicoPagamento

| Membro | Assinatura |
|---|---|
| Atributo | `- processador: ProcessadorPagamento` (final) |
| Atributo | `- comprovante: GeradorComprovante` (final) |
| Atributo | `- antifraude: ValidadorAntifraude` (final) |
| Construtor | `+ ServicoPagamento(factory: PagamentoFactory)` |
| Método | `+ pagar(numeroPedido: String, valor: BigDecimal): String` |

## 2. Relacionamentos

Sempre no sentido origem → destino.

### Herança (linha cheia, triângulo vazio)

| Origem | Destino |
|---|---|
| PedidoPresencial | Pedido |
| PedidoDelivery | Pedido |
| PedidoApp | Pedido |
| PedidoTelefone | Pedido |

### Implementação (linha tracejada, triângulo vazio)

| Origem | Destino |
|---|---|
| PedidoPresencialFactory | PedidoFactory |
| PedidoDeliveryFactory | PedidoFactory |
| PedidoAppFactory | PedidoFactory |
| PedidoTelefoneFactory | PedidoFactory |
| PagFacilFactory | PagamentoFactory |
| BancoDoValeFactory | PagamentoFactory |
| ProcessadorPagFacil | ProcessadorPagamento |
| ProcessadorBancoDoVale | ProcessadorPagamento |
| ComprovantePagFacil | GeradorComprovante |
| ComprovanteBancoDoVale | GeradorComprovante |
| AntifraudePagFacil | ValidadorAntifraude |
| AntifraudeBancoDoVale | ValidadorAntifraude |

### Associação (linha cheia com seta: a origem guarda a referência num atributo)

| Origem | Destino | Atributo | Multiplicidade no destino |
|---|---|---|---|
| Pedido | Cliente | `cliente` | 1 |
| Pedido | Restaurante | `restaurante` | 1 |
| Pedido | Entregador | `entregador` | 0..1 |
| ConfiguracaoPlataforma | ConfiguracaoPlataforma | `INSTANCIA` (static) | 1 |
| GeradorIdPedido | GeradorIdPedido | `INSTANCIA` (static) | 1 |
| PedidoPresencialFactory | GeradorIdPedido | `gerador` | 1 |
| PedidoDeliveryFactory | GeradorIdPedido | `gerador` | 1 |
| PedidoAppFactory | GeradorIdPedido | `gerador` | 1 |
| PedidoTelefoneFactory | GeradorIdPedido | `gerador` | 1 |
| PedidoTelefoneFactory | ConfiguracaoPlataforma | `config` | 1 |
| ServicoPagamento | ProcessadorPagamento | `processador` | 1 |
| ServicoPagamento | GeradorComprovante | `comprovante` | 1 |
| ServicoPagamento | ValidadorAntifraude | `antifraude` | 1 |
| DemonstracaoE1 | ConfiguracaoPlataforma | `config` | 1 |
| DemonstracaoE1 | GeradorIdPedido | `gerador` | 1 |
| MenuConsole | ConfiguracaoPlataforma | `config` | 1 |
| MenuConsole | GeradorIdPedido | `gerador` | 1 |
| MenuConsole | PedidoFactory | `canais` (Map) | 0..* |
| MenuConsole | PagamentoFactory | `provedores` (Map) | 0..* |
| MenuConsole | Restaurante | `restaurantes` (List) | 1..* |
| MenuConsole | Restaurante | `restaurante` (selecionado) | 1 |
| MenuConsole | Cliente | `cliente` | 1 |
| MenuConsole | Pedido | `pedidos` (List) | 0..* |

As duas autoassociações do Singleton (`INSTANCIA`) são opcionais no desenho. Os diagramas da E1 representam isso só com o atributo sublinhado.

### Agregação (losango vazio no lado do todo)

| Todo (origem) | Parte (destino) | Atributo | Multiplicidade da parte |
|---|---|---|---|
| Restaurante | ItemCardapio | `cardapio` | 0..* |
| Pedido | ItemCardapio | `itens` | 0..* |

É agregação, e não composição, porque o mesmo objeto `ItemCardapio` está no cardápio e nos pedidos ao mesmo tempo, e continua existindo se um pedido deixar de existir.

### Composição (losango cheio no lado do todo)

| Todo (origem) | Parte (destino) | Atributo | Multiplicidade da parte |
|---|---|---|---|
| MenuConsole | MenuConsole.Opcao | `opcoes` (Map) | 1..* |

As opções são criadas no construtor do menu e não existem fora dele. Fora isso, não há composição no código: nenhum outro objeto é criado e possuído com exclusividade por outro.

### Dependência (linha tracejada com seta: a origem usa o destino só como parâmetro, retorno ou variável local)

| Origem | Destino | Como usa |
|---|---|---|
| Cliente | PedidoFactory | parâmetro de `fazerPedido` («usa») |
| Cliente | Restaurante | parâmetro de `fazerPedido` |
| Cliente | Pedido | retorno de `fazerPedido` |
| Entregador | Pedido | parâmetro de `aceitarEntrega` |
| PedidoPresencialFactory | PedidoPresencial | «cria» |
| PedidoDeliveryFactory | PedidoDelivery | «cria» |
| PedidoAppFactory | PedidoApp | «cria» |
| PedidoTelefoneFactory | PedidoTelefone | «cria» |
| Fábricas de pedido (as 4) | Cliente, Restaurante | parâmetros de `criarPedido` |
| PagFacilFactory | ProcessadorPagFacil, ComprovantePagFacil, AntifraudePagFacil | «cria» |
| BancoDoValeFactory | ProcessadorBancoDoVale, ComprovanteBancoDoVale, AntifraudeBancoDoVale | «cria» |
| ServicoPagamento | PagamentoFactory | parâmetro do construtor |
| Main | ConfiguracaoPlataforma, GeradorIdPedido | `getInstance()` |
| Main | PedidoPresencialFactory, PedidoDeliveryFactory, PedidoAppFactory, PedidoTelefoneFactory | «cria» |
| Main | PagFacilFactory, BancoDoValeFactory | «cria» |
| Main | DemonstracaoE1, MenuConsole | «cria» |
| DemonstracaoE1 | Restaurante, ItemCardapio, Cliente, Entregador, Pedido | «cria» ou variável local |
| DemonstracaoE1 | as 4 fábricas de pedido, PagFacilFactory, BancoDoValeFactory, ServicoPagamento | «cria» |
| MenuConsole | DemonstracaoE1 | «cria» em `rodarDemonstracao()` e chama `criarRestaurante()` / `criarCliente()` |
| MenuConsole | Restaurante, ItemCardapio, Entregador, ServicoPagamento | «cria» |

Num diagrama geral, as dependências do `DemonstracaoE1` deixam o desenho muito carregado. Uma opção é mostrar só a dependência `MenuConsole → DemonstracaoE1` e as associações com os Singletons.

## 3. Papéis de cada padrão

### Singleton (RF03)

| Papel | Classe |
|---|---|
| Singleton | `ConfiguracaoPlataforma` |
| Singleton | `GeradorIdPedido` |
| Cliente que obtém a instância | `Main` (única classe que chama `getInstance()`) |
| Quem recebe a instância injetada | `PedidoPresencialFactory`, `PedidoDeliveryFactory`, `PedidoAppFactory`, `PedidoTelefoneFactory`, `DemonstracaoE1`, `MenuConsole` |

### Factory Method (RF04)

| Papel GoF | Classe |
|---|---|
| Creator | `PedidoFactory` (interface) |
| ConcreteCreator | `PedidoPresencialFactory`, `PedidoDeliveryFactory`, `PedidoAppFactory`, `PedidoTelefoneFactory` |
| Product | `Pedido` (classe abstrata) |
| ConcreteProduct | `PedidoPresencial`, `PedidoDelivery`, `PedidoApp`, `PedidoTelefone` |
| Cliente | `Cliente` (`fazerPedido` delega a criação); `MenuConsole` e `DemonstracaoE1` escolhem a fábrica |

| ConcreteCreator | cria | Canal |
|---|---|---|
| PedidoPresencialFactory | PedidoPresencial | Balcão (`PRESENCIAL`) |
| PedidoDeliveryFactory | PedidoDelivery | Delivery (`DELIVERY`) |
| PedidoAppFactory | PedidoApp | App (`APP`) |
| PedidoTelefoneFactory | PedidoTelefone | Telefone (`TELEFONE`) |

### Abstract Factory (RF05)

| Papel GoF | Classe |
|---|---|
| AbstractFactory | `PagamentoFactory` |
| ConcreteFactory | `PagFacilFactory`, `BancoDoValeFactory` |
| AbstractProduct | `ProcessadorPagamento`, `GeradorComprovante`, `ValidadorAntifraude` |
| ConcreteProduct | as 6 classes da tabela abaixo |
| Client | `ServicoPagamento` |

| Família | ProcessadorPagamento | GeradorComprovante | ValidadorAntifraude |
|---|---|---|---|
| PagFacilFactory | ProcessadorPagFacil | ComprovantePagFacil | AntifraudePagFacil |
| BancoDoValeFactory | ProcessadorBancoDoVale | ComprovanteBancoDoVale | AntifraudeBancoDoVale |

## 4. Diagramas feitos a partir deste levantamento

Os diagramas da v0.7 foram redesenhados a partir das seções 1 a 3:

- `docs/diagramas/diagrama_geral_por_padroes.png`: visão geral, com uma cor por padrão e legenda.
- `docs/diagramas/diagrama_geral.png`: a mesma visão geral, sem cores.
- `docs/diagramas/singleton.png`, `docs/diagramas/factory_method.png` e `docs/diagramas/abstract_factory.png`: diagramas de cada padrão.

Nos diagramas gerais, os getters e setters, os métodos auxiliares de leitura do `MenuConsole` e as dependências locais da `DemonstracaoE1` ficaram de fora para o desenho caber na página. Pelo mesmo motivo, não há seta da `Main` para as seis fábricas (uma nota descreve a criação), das classes que recebem os Singletons até eles (estão no diagrama do Singleton) nem do `MenuConsole` para `Restaurante`, `Cliente`, `Pedido` e `ServicoPagamento`: essas ligações aparecem só nos atributos.
