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
javac -d out $(find src -name "*.java")
java -cp out br.udesc.ceavi.ppr.rangoja.Main
```

**IntelliJ:** abra a pasta do projeto, marque `src/` como Sources Root (se ainda não estiver marcado) e rode a classe `Main`. A saída aparece no console da IDE.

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

## Padrões de projeto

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

A justificativa de cada padrão (problema, classes participantes, diagrama e alternativa descartada) fica em [`docs/padroes.md`](docs/padroes.md).

### Diagrama de classes geral

Cada cor representa um padrão, conforme a legenda.

![Diagrama de classes geral](docs/diagramas/diagrama_geral.png)

## Organização da equipe

**Backlog:** [Trello do projeto](https://trello.com/b/hcn36mdf/rangoja-55ppr23)

Cada card do Trello tem um prefixo que indica o tipo de trabalho:

| Prefixo    | Significado                                          |
| ---------- | ---------------------------------------------------- |
| `[HUMANO]` | Decisão de projeto tomada pela equipe                |
| `[IA]`     | Código gerado com apoio de IA e revisado pela equipe |
| `[DOCS]`   | Documentação                                         |
| `[GIT]`    | Versionamento e entrega                              |

**Branches:** a `main` só recebe código por Pull Request aprovado. Cada padrão é desenvolvido em uma branch própria, por exemplo `feature/singleton`.

**Commits:** a mensagem começa com `[HUMANO]` ou `[IA]`, para deixar claro no histórico o que foi escrito pela equipe e o que foi gerado com apoio de IA.

**Revisão:** todo Pull Request passa por revisão de outro integrante antes do merge.

**Versões:** cada entrega é marcada por uma tag, que registra no histórico o commit entregue.

| Tag       | Marco                                            | Prazo             |
| --------- | ------------------------------------------------ | ----------------- |
| `v0.1`    | Organização do projeto                           | 12/12/2026        |
| `v1.0`    | E1: Singleton, Factory Method e Abstract Factory | 13/12/2026, 23h59 |
| `v2.0`    | E2: Builder e padrões estruturais                | 25/01/2027, 23h59 |
| `v3.0-rc` | Checkpoint da E3                                 | 31/01/2027, 23h59 |
| `v3.0`    | E3: padrões comportamentais e apresentação       | 02/02/2027        |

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
│   │   ├── diagrama_inicial.pdf
│   │   ├── factory_method.png
│   │   └── singleton.png
│   ├── 02 - Projeto RangoJá - Enunciado.pdf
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
