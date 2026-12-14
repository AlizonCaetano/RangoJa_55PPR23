package br.udesc.ceavi.ppr.rangoja.console;

import br.udesc.ceavi.ppr.rangoja.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.ppr.rangoja.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.rangoja.factory.PedidoFactory;
import br.udesc.ceavi.ppr.rangoja.model.Cliente;
import br.udesc.ceavi.ppr.rangoja.model.Entregador;
import br.udesc.ceavi.ppr.rangoja.model.ItemCardapio;
import br.udesc.ceavi.ppr.rangoja.model.Pedido;
import br.udesc.ceavi.ppr.rangoja.model.Restaurante;
import br.udesc.ceavi.ppr.rangoja.pagamento.PagamentoFactory;
import br.udesc.ceavi.ppr.rangoja.pagamento.ServicoPagamento;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import static br.udesc.ceavi.ppr.rangoja.console.DemonstracaoE1.REAL;

public class MenuConsole {

    private record Opcao(String descricao, Runnable acao) {}

    private final ConfiguracaoPlataforma config;
    private final GeradorIdPedido gerador;
    private final boolean configUnica;
    private final boolean geradorUnico;
    private final Map<String, PedidoFactory> canais;
    private final Map<String, PagamentoFactory> provedores;
    private final Map<String, Opcao> opcoes = new LinkedHashMap<>();

    private final List<Restaurante> restaurantes = new ArrayList<>(List.of(DemonstracaoE1.criarRestaurante()));
    private Restaurante restaurante = restaurantes.get(0);
    private final Cliente cliente = DemonstracaoE1.criarCliente();
    private final List<Pedido> pedidos = new ArrayList<>();
    private final Scanner entrada = new Scanner(System.in, StandardCharsets.UTF_8);
    private int totalEntregadores = 0;
    private boolean executando = true;

    public MenuConsole(ConfiguracaoPlataforma config, GeradorIdPedido gerador,
                       boolean configUnica, boolean geradorUnico,
                       Map<String, PedidoFactory> canais, Map<String, PagamentoFactory> provedores) {
        this.config = config;
        this.gerador = gerador;
        this.configUnica = configUnica;
        this.geradorUnico = geradorUnico;
        this.canais = canais;
        this.provedores = provedores;

        opcoes.put("1", new Opcao("Cadastrar restaurante (RF01)", this::cadastrarRestaurante));
        opcoes.put("2", new Opcao("Trocar de restaurante", this::trocarRestaurante));
        opcoes.put("3", new Opcao("Ver cardápio (RF01)", this::verCardapio));
        opcoes.put("4", new Opcao("Cadastrar item no cardápio (RF01)", this::cadastrarItem));
        opcoes.put("5", new Opcao("Criar pedido (RF02 e RF04)", this::criarPedido));
        opcoes.put("6", new Opcao("Listar pedidos criados", this::listarPedidos));
        opcoes.put("7", new Opcao("Atribuir entregador a um pedido", this::atribuirEntregador));
        opcoes.put("8", new Opcao("Pagar pedido (RF05)", this::pagarPedido));
        opcoes.put("9", new Opcao("Configurações e prova do Singleton (RF03)", this::mostrarConfiguracoes));
        opcoes.put("10", new Opcao("Rodar a demonstração completa", this::rodarDemonstracao));
        opcoes.put("0", new Opcao("Sair", () -> executando = false));
    }

    public void executar() {
        while (executando) {
            System.out.println("\n===== RangoJá - " + restaurante.getNome() + " =====");
            opcoes.forEach((codigo, opcao) -> System.out.println(codigo + " - " + opcao.descricao()));
            String escolha = ler("Escolha uma opção: ");
            if (escolha == null) {
                break;
            }
            Opcao opcao = opcoes.get(escolha);
            if (opcao == null) {
                System.out.println("Opção inválida: " + escolha);
                continue;
            }
            try {
                opcao.acao().run();
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida: digite um número.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("Até logo!");
    }

    private void cadastrarRestaurante() {
        String nome = lerObrigatorio("Nome do restaurante: ");
        String endereco = lerObrigatorio("Endereço: ");
        restaurante = new Restaurante("R" + (restaurantes.size() + 1), nome, endereco);
        restaurantes.add(restaurante);
        System.out.println("Restaurante " + nome + " cadastrado e selecionado. Cadastre os itens pela opção 4.");
    }

    private void trocarRestaurante() {
        List<String> nomes = new ArrayList<>();
        restaurantes.forEach(r -> nomes.add(r.getNome() + " - " + r.getEndereco()
                + " (" + r.getCardapio().size() + " item(ns))"));
        restaurante = escolher("Restaurante:", nomes, restaurantes);
        System.out.println("Restaurante selecionado: " + restaurante.getNome());
    }

    private void verCardapio() {
        System.out.println(restaurante.getNome() + " - " + restaurante.getEndereco());
        List<ItemCardapio> cardapio = restaurante.getCardapio();
        if (cardapio.isEmpty()) {
            System.out.println("  Cardápio vazio. Use a opção 4 para cadastrar itens.");
        }
        for (int i = 0; i < cardapio.size(); i++) {
            ItemCardapio item = cardapio.get(i);
            System.out.println("  " + (i + 1) + " - " + item.getNome() + " (" + item.getCategoria() + ") "
                    + REAL.format(item.getPreco()) + " | " + item.getTempoPreparoMin() + " min"
                    + " | " + item.getDescricao());
        }
    }

    private void cadastrarItem() {
        String nome = lerObrigatorio("Nome: ");
        String descricao = lerObrigatorio("Descrição: ");
        BigDecimal preco = lerPreco("Preço (ex.: 12,90): ");
        String categoria = lerObrigatorio("Categoria: ");
        int tempoPreparo = lerInteiro("Tempo de preparo em minutos: ");
        if (tempoPreparo < 0) {
            throw new IllegalArgumentException("O tempo de preparo não pode ser negativo.");
        }
        restaurante.adicionarItem(new ItemCardapio(nome, descricao, preco, categoria, tempoPreparo));
        System.out.println("Item " + nome + " cadastrado por " + REAL.format(preco) + ".");
    }

    private void criarPedido() {
        if (restaurante.getCardapio().isEmpty()) {
            throw new IllegalStateException("O cardápio de " + restaurante.getNome() + " está vazio. Use a opção 4.");
        }
        List<String> nomesCanais = new ArrayList<>(canais.keySet());
        String nomeCanal = escolher("Canal de venda:", nomesCanais, nomesCanais);

        List<ItemCardapio> escolhidos = new ArrayList<>();
        verCardapio();
        while (true) {
            String texto = ler("Número do item (0 para terminar): ");
            if (texto == null || texto.equals("0")) {
                break;
            }
            try {
                int indice = Integer.parseInt(texto);
                ItemCardapio item = restaurante.getCardapio().get(indice - 1);
                escolhidos.add(item);
                System.out.println("  + " + item.getNome());
            } catch (NumberFormatException | IndexOutOfBoundsException e) {
                System.out.println("Item inválido: " + texto);
            }
        }
        if (escolhidos.isEmpty()) {
            throw new IllegalArgumentException("Pedido não criado: nenhum item escolhido.");
        }

        Pedido pedido = cliente.fazerPedido(canais.get(nomeCanal), restaurante);
        escolhidos.forEach(pedido::adicionarItem);
        pedidos.add(pedido);

        System.out.println("Pedido " + pedido.getNumero() + " criado no canal " + nomeCanal);
        System.out.println("  Classe concreta: " + pedido.getClass().getSimpleName());
        System.out.println("  Subtotal: " + REAL.format(pedido.getSubtotal()));
        System.out.println("  Taxa do canal: " + REAL.format(pedido.getTaxaCanal()));
        System.out.println("  Total: " + REAL.format(pedido.calcularTotal()));
        System.out.println("  " + pedido.getDetalhesCanal());
    }

    private void listarPedidos() {
        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido criado ainda.");
            return;
        }
        for (int i = 0; i < pedidos.size(); i++) {
            System.out.println("  " + (i + 1) + " - " + descreverPedido(pedidos.get(i)));
        }
    }

    private void atribuirEntregador() {
        Pedido pedido = escolherPedido();
        String nome = lerObrigatorio("Nome do entregador: ");
        String veiculo = lerObrigatorio("Veículo: ");
        totalEntregadores++;
        Entregador entregador = new Entregador("E" + totalEntregadores, nome, veiculo, true);
        entregador.aceitarEntrega(pedido);
        System.out.println("Entregador " + entregador.getNome() + " aceitou o pedido " + pedido.getNumero());
    }

    private void pagarPedido() {
        Pedido pedido = escolherPedido();
        List<String> nomesProvedores = new ArrayList<>(provedores.keySet());
        String provedor = escolher("Provedor de pagamento:", nomesProvedores, nomesProvedores);
        ServicoPagamento servico = new ServicoPagamento(provedores.get(provedor));
        System.out.println(servico.pagar(pedido.getNumero(), pedido.calcularTotal()));
    }

    private void mostrarConfiguracoes() {
        System.out.println("Taxa de serviço: " + REAL.format(config.getTaxaServico()));
        System.out.println("Raio máximo de entrega: " + config.getRaioMaximoKm() + " km");
        System.out.println("Taxa de atendimento por telefone: " + REAL.format(config.getTaxaAtendimentoTelefone()));
        System.out.println("config == ConfiguracaoPlataforma.getInstance(): " + configUnica);
        System.out.println("gerador == GeradorIdPedido.getInstance(): " + geradorUnico);
        System.out.println("Identidade na memória: config @" + Integer.toHexString(System.identityHashCode(config))
                + " | gerador @" + Integer.toHexString(System.identityHashCode(gerador)));
    }

    private void rodarDemonstracao() {
        new DemonstracaoE1(config, gerador, configUnica, geradorUnico).executar();
    }

    private Pedido escolherPedido() {
        if (pedidos.isEmpty()) {
            throw new IllegalStateException("Nenhum pedido criado ainda. Use a opção 5.");
        }
        List<String> descricoes = new ArrayList<>();
        pedidos.forEach(pedido -> descricoes.add(descreverPedido(pedido)));
        return escolher("Pedido:", descricoes, pedidos);
    }

    private <T> T escolher(String titulo, List<String> descricoes, List<T> valores) {
        System.out.println(titulo);
        for (int i = 0; i < descricoes.size(); i++) {
            System.out.println("  " + (i + 1) + " - " + descricoes.get(i));
        }
        int indice = lerInteiro("Número: ");
        if (indice < 1 || indice > valores.size()) {
            throw new IllegalArgumentException("Número fora da lista: " + indice);
        }
        return valores.get(indice - 1);
    }

    private String descreverPedido(Pedido pedido) {
        String entregador = pedido.getEntregador() == null ? "-" : pedido.getEntregador().getNome();
        return pedido.getNumero() + " [" + pedido.getCanal() + "] " + pedido.getRestaurante().getNome() + " | "
                + pedido.getItens().size() + " item(ns) | Total: " + REAL.format(pedido.calcularTotal())
                + " | Status: " + pedido.getStatus() + " | Entregador: " + entregador;
    }

    private String ler(String rotulo) {
        System.out.print(rotulo);
        if (!entrada.hasNextLine()) {
            executando = false;
            return null;
        }
        return entrada.nextLine().trim();
    }

    private String lerObrigatorio(String rotulo) {
        String texto = ler(rotulo);
        if (texto == null || texto.isEmpty()) {
            throw new IllegalArgumentException("Campo obrigatório não preenchido.");
        }
        return texto;
    }

    private int lerInteiro(String rotulo) {
        return Integer.parseInt(lerObrigatorio(rotulo));
    }

    private BigDecimal lerPreco(String rotulo) {
        String texto = lerObrigatorio(rotulo).replace(',', '.');
        try {
            BigDecimal preco = new BigDecimal(texto);
            if (preco.signum() <= 0) {
                throw new IllegalArgumentException("O preço deve ser maior que zero.");
            }
            return preco;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Preço inválido: " + texto);
        }
    }
}
