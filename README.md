# RangoJá

Núcleo de uma plataforma de pedidos e delivery para restaurantes do Alto Vale do Itajaí, desenvolvido como projeto da disciplina **55PPR Padrões de Projeto** (Engenharia de Software, UDESC CEAVI, Prof. Ivens Diego Müller).

O foco é um domínio bem projetado e fácil de estender, em que cada padrão de projeto resolve um problema real do negócio. Não há interface gráfica nem banco de dados: a interação é por console e os dados ficam em memória.

## Integrantes

| Nome                 | GitHub          |
| -------------------- | --------------- |
| Alison Caetano       | @AlizonCaetano  |
| Caio Negrelli        | @CaioNegrelli   |
| Jessica Schulze      | @SchulzeJessica |

## Como compilar e executar

O RangoJá é uma aplicação de linha de comando (CLI): toda a interação acontece no terminal, sem interface gráfica. Java puro, sem frameworks nem bibliotecas externas.

### Opção recomendada: Docker

Com o Docker, ninguém precisa instalar o JDK: a imagem `eclipse-temurin:17-jdk` traz o compilador e a JVM, e o sistema roda igual em qualquer máquina.

Requisito: [Docker](https://docs.docker.com/get-docker/) instalado e em execução.

No terminal, na pasta do projeto (no VS Code: menu **Terminal > New Terminal**):

```bash
docker build -t rangoja .
docker run --rm -it rangoja
docker run --rm rangoja java -cp out br.udesc.ceavi.ppr.rangoja.Main demo
docker run --rm -it --entrypoint bash rangoja
```

- `docker build` compila o código dentro da imagem. Repita esse comando sempre que alterar o código.
- `docker run --rm -it rangoja` abre o menu interativo, em que é possível ver e cadastrar itens do cardápio, criar pedidos por canal, atribuir entregador, pagar e conferir as configurações. A opção `-it` permite digitar no terminal e a opção `--rm` remove o container ao sair.
- `docker run --rm rangoja java -cp out br.udesc.ceavi.ppr.rangoja.Main demo` roda o roteiro de demonstração da E1 (RF01 a RF05) do início ao fim, sem pedir nada ao usuário.
- `docker run --rm -it --entrypoint bash rangoja` abre um terminal dentro do container. O código já compilado fica em `out/`, e dá para rodar o `java -cp out br.udesc.ceavi.ppr.rangoja.Main` (com ou sem `demo`) manualmente. Para sair, digite `exit`.

### Alternativa: JDK instalado na máquina

Requisito: **JDK 17 ou superior**.

**Terminal (Linux, macOS ou Git Bash):**

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out br.udesc.ceavi.ppr.rangoja.Main        # abre o menu
java -cp out br.udesc.ceavi.ppr.rangoja.Main demo   # roda o roteiro da E1
```

**PowerShell (Windows, inclusive o terminal do IntelliJ):**

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out br.udesc.ceavi.ppr.rangoja.Main
java -cp out br.udesc.ceavi.ppr.rangoja.Main demo
```

A opção `-encoding UTF-8` evita que os acentos do código quebrem em máquinas Windows, onde a codificação padrão não é UTF-8.

**IntelliJ:**

1. **File > Open** e escolha a pasta raiz do projeto.
2. Em **File > Project Structure > Project**, selecione o SDK 17 (ou superior) e o Language level 17.
3. Se `src/` não estiver marcado como fonte, clique com o botão direito nele e escolha **Mark Directory as > Sources Root**.
4. Abra a classe `Main` e clique no ▶ ao lado do `main`. O menu aparece no console da IDE.
5. Para rodar o roteiro de demonstração, em **Run > Edit Configurations**, coloque `demo` em **Program arguments**.

As pastas `.idea/` e `out/` criadas pela IDE já estão no `.gitignore`.

## Funcionalidades

| Código      | Requisito                                                      | Entrega | Status   |
| ----------- | -------------------------------------------------------------- | ------- | -------- |
| RF01        | Cadastro de restaurantes e itens de cardápio                   | E1      | Pronto   |
| RF02        | Pedidos com um ou mais itens e cálculo do subtotal             | E1      | Pronto   |
| RF03        | Configurações globais e identificadores únicos de pedido       | E1      | Pronto   |
| RF04        | Pedidos conforme o canal de venda                              | E1      | Pronto   |
| RF05        | Pagamento por diferentes provedores                            | E1      | Pronto   |
| RF06 a RF09 | Lanches personalizados, rastreamento, checkout e extras        | E2      | Pendente |
| RF10 a RF14 | Frete e cupons, fluxo do pedido, status, carrinho e menu final | E3      | Pendente |

Valores monetários são representados com `BigDecimal`, para evitar erros de arredondamento de ponto flutuante.

Na E1, todos os requisitos podem ser exercitados de duas formas: pelo roteiro de demonstração (`Main demo`) e pelo menu interativo (`Main` sem argumento), que permite ver e cadastrar itens do cardápio, criar pedidos por canal, atribuir entregador, pagar por provedor e conferir as configurações. O menu final que integra todas as funcionalidades é o RF14, da E3.

## Requisitos e padrões aplicados

| Padrão           | Categoria      | Entrega | Status   |
| ---------------- | -------------- | ------- | -------- |
| Singleton        | Criacional     | E1      | Pronto   |
| Factory Method   | Criacional     | E1      | Pronto   |
| Abstract Factory | Criacional     | E1      | Pronto   |
| Builder          | Criacional     | E2      | Pendente |
| Adapter          | Estrutural     | E2      | Pendente |
| Facade           | Estrutural     | E2      | Pendente |
| Decorator        | Estrutural     | E2      | Pendente |
| Strategy         | Comportamental | E3      | Pendente |
| Template Method  | Comportamental | E3      | Pendente |
| Observer         | Comportamental | E3      | Pendente |
| Command          | Comportamental | E3      | Pendente |

A justificativa completa de cada padrão (problema, classes participantes, diagrama e alternativa descartada) fica em [`docs/padroes.md`](docs/padroes.md). Abaixo, um resumo dos padrões da E1.

### Singleton (RF03)

**Problema:** a configuração da plataforma (taxa de serviço, raio máximo de entrega e taxa de atendimento por telefone) e o contador dos números de pedido precisam ser únicos. Se cada canal tivesse o seu contador, dois pedidos poderiam sair com o mesmo número.

**Classes:** `config/ConfiguracaoPlataforma` e `config/GeradorIdPedido`, com construtor privado e inicialização ansiosa. O `proximoId()` é `synchronized`. Só a `Main` chama `getInstance()` e repassa os objetos pelo construtor, para evitar a dependência escondida.

```java
ConfiguracaoPlataforma config = ConfiguracaoPlataforma.getInstance();
GeradorIdPedido gerador = GeradorIdPedido.getInstance();
canais.put("Telefone", new PedidoTelefoneFactory(gerador, config));
```

### Factory Method (RF04)

**Problema:** cada canal de venda cria um pedido com regras diferentes. O balcão não tem entrega, o delivery usa o endereço do cliente, o app gera um código de rastreamento e o telefone cobra a taxa de atendimento. Sem o padrão, essa escolha viraria um `if/else` dentro do `Cliente`.

**Classes:** `factory/PedidoFactory` (criador), `PedidoPresencialFactory`, `PedidoDeliveryFactory`, `PedidoAppFactory` e `PedidoTelefoneFactory` (criadores concretos), `model/Pedido` (produto abstrato) e `PedidoPresencial`, `PedidoDelivery`, `PedidoApp` e `PedidoTelefone` (produtos concretos). O `Cliente` recebe a fábrica e delega a criação.

```java
Pedido pedido = cliente.fazerPedido(canais.get(nomeCanal), restaurante);
System.out.println("  Total: " + REAL.format(pedido.calcularTotal()));
```

### Abstract Factory (RF05)

**Problema:** cada provedor de pagamento tem três componentes que precisam ser do mesmo provedor: processador, gerador de comprovante e validador antifraude. A fábrica garante que a família inteira seja compatível.

**Classes:** `pagamento/PagamentoFactory` (fábrica abstrata), `PagFacilFactory` e `BancoDoValeFactory` (fábricas concretas), `ProcessadorPagamento`, `GeradorComprovante` e `ValidadorAntifraude` (produtos abstratos), seis produtos concretos e o `ServicoPagamento`, que recebe a fábrica pelo construtor.

```java
ServicoPagamento servico = new ServicoPagamento(provedores.get(provedor));
System.out.println(servico.pagar(pedido.getNumero(), pedido.calcularTotal()));
```

### Diagrama de classes geral

Cada cor representa um padrão, conforme a legenda.

![Diagrama de classes geral](docs/diagramas/diagrama_geral.png)

O levantamento de todas as classes, atributos, métodos, relacionamentos e papéis de cada padrão, usado como base para o diagrama, fica em [`docs/levantamento-diagrama.md`](docs/levantamento-diagrama.md).

## Fluxo de trabalho do grupo

**Backlog:** [Trello do projeto](https://trello.com/b/hcn36mdf/rangoja-55ppr23)

Cada card do Trello tem um prefixo que indica o tipo de trabalho:

| Prefixo    | Significado                                          |
| ---------- | ---------------------------------------------------- |
| `[HUMANO]` | Decisão de projeto tomada pela equipe                |
| `[IA]`     | Código gerado com apoio de IA e revisado pela equipe |
| `[DOCS]`   | Documentação                                         |
| `[GIT]`    | Versionamento e entrega                              |

**Branches:** a `main` só recebe código por Pull Request aprovado. Cada padrão ou etapa é desenvolvido em uma branch própria:

| Branch                         | Conteúdo                                                 |
| ------------------------------ | -------------------------------------------------------- |
| `chore/organizacao`            | Organização inicial: README, Docker e esqueleto Java     |
| `feature/caio-classes-dominio` | Etapa 0: classes de domínio e diagrama inicial           |
| `feature/singleton`            | RF03: Singleton                                          |
| `feature/factory_method`       | RF04: Factory Method                                     |
| `feature/abstract-factory`     | RF05: Abstract Factory                                   |
| `feature/main-demonstracao`    | Canal telefone, regras por canal e roteiro da E1         |
| `feature/menu-console`         | Menu interativo de console                               |
| `docs/readme-levantamento`     | README e levantamento para o diagrama geral              |

**Pull Requests:** a organização inicial e os três padrões da E1 entraram na `main` pelos PRs #1 (`chore/organizacao`), #3 (`feature/singleton`), #4 (`feature/factory_method`) e #5 (`feature/abstract-factory`).

**Commits:** a mensagem começa com `[HUMANO]` ou `[IA]`, para deixar claro no histórico o que foi escrito pela equipe e o que foi gerado com apoio de IA.

**Revisão:** todo Pull Request passa por revisão de outro integrante antes do merge.

## Status das entregas

Cada versão é marcada por uma tag, que registra no histórico o commit correspondente. As entregas oficiais são `v1.0`, `v2.0`, `v3.0-rc` e `v3.0`.

| Tag       | Marco                                                   | Data / prazo      | Status    |
| --------- | ------------------------------------------------------- | ----------------- | --------- |
| `v0.1`    | Organização do projeto                                  | 12/12/2026        | Feito     |
| `v0.2`    | Singleton (RF03)                                        | 13/12/2026        | Feito     |
| `v0.3`    | Factory Method (RF04)                                   | 13/12/2026        | Feito     |
| `v0.4`    | Abstract Factory (RF05)                                 | 13/12/2026        | Feito     |
| `v0.5`    | Canal telefone, regras por canal e roteiro da E1        | 13/12/2026        | Feito     |
| `v0.6`    | Menu interativo de console                              | 13/12/2026        | Feito     |
| `v1.0`    | E1: Singleton, Factory Method e Abstract Factory        | 13/12/2026, 23h59 | Pendente  |
| `v2.0`    | E2: Builder e padrões estruturais                       | 25/01/2027, 23h59 | Pendente  |
| `v3.0-rc` | Checkpoint da E3                                        | 31/01/2027, 23h59 | Pendente  |
| `v3.0`    | E3: padrões comportamentais e apresentação              | 02/02/2027        | Pendente  |

## Estrutura do projeto

```
RangoJa_55PPR23/
├── .dockerignore
├── .gitignore
├── Dockerfile
├── README.md
├── docs/
│   ├── diagramas/
│   │   ├── abstract_factory.png
│   │   ├── diagrama_geral.png
│   │   ├── diagrama_geral_por_padroes.png
│   │   ├── diagrama_inicial.pdf
│   │   ├── factory_method.png
│   │   └── singleton.png
│   ├── 02 - Projeto RangoJá - Enunciado.pdf
│   ├── levantamento-diagrama.md
│   └── padroes.md
└── src/
    └── br/udesc/ceavi/ppr/rangoja/
        ├── Main.java
        ├── config/
        │   ├── ConfiguracaoPlataforma.java
        │   └── GeradorIdPedido.java
        ├── console/
        │   ├── DemonstracaoE1.java
        │   └── MenuConsole.java
        ├── factory/
        │   ├── PedidoFactory.java
        │   ├── PedidoPresencialFactory.java
        │   ├── PedidoDeliveryFactory.java
        │   ├── PedidoAppFactory.java
        │   └── PedidoTelefoneFactory.java
        ├── model/
        │   ├── Pedido.java
        │   ├── PedidoPresencial.java
        │   ├── PedidoDelivery.java
        │   ├── PedidoApp.java
        │   ├── PedidoTelefone.java
        │   ├── Cliente.java
        │   ├── Restaurante.java
        │   ├── ItemCardapio.java
        │   └── Entregador.java
        └── pagamento/
            ├── PagamentoFactory.java
            ├── ProcessadorPagamento.java
            ├── GeradorComprovante.java
            ├── ValidadorAntifraude.java
            ├── PagFacilFactory.java
            ├── BancoDoValeFactory.java
            ├── ProcessadorPagFacil.java
            ├── ProcessadorBancoDoVale.java
            ├── ComprovantePagFacil.java
            ├── ComprovanteBancoDoVale.java
            ├── AntifraudePagFacil.java
            ├── AntifraudeBancoDoVale.java
            └── ServicoPagamento.java
```

## Declaração de uso de IA

A equipe usa ferramentas de IA como apoio no projeto, conforme permitido pelo enunciado. A IA foi usada para:

- organizar o backlog e a estrutura inicial do repositório;
- gerar código a partir das decisões de projeto tomadas pela equipe;
- revisar documentação;
- redesenhar os diagramas de classes a partir dos esboços feitos pela equipe no UMLet.

As decisões de projeto (escolha das classes, interfaces e de onde cada padrão se aplica) são da equipe. Todo código gerado com apoio de IA é revisado por um integrante antes de entrar na `main`, e os commits correspondentes são marcados com o prefixo `[IA]`. Qualquer integrante está preparado para explicar qualquer parte do código.
