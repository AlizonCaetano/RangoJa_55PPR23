package br.udesc.ceavi.ppr.rangoja.console;

import br.udesc.ceavi.ppr.rangoja.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.ppr.rangoja.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.rangoja.factory.PedidoAppFactory;
import br.udesc.ceavi.ppr.rangoja.factory.PedidoDeliveryFactory;
import br.udesc.ceavi.ppr.rangoja.factory.PedidoFactory;
import br.udesc.ceavi.ppr.rangoja.factory.PedidoPresencialFactory;
import br.udesc.ceavi.ppr.rangoja.factory.PedidoTelefoneFactory;
import br.udesc.ceavi.ppr.rangoja.model.*;
import br.udesc.ceavi.ppr.rangoja.pagamento.BancoDoValeFactory;
import br.udesc.ceavi.ppr.rangoja.pagamento.PagFacilFactory;
import br.udesc.ceavi.ppr.rangoja.pagamento.ServicoPagamento;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class DemonstracaoE1 {

    static final NumberFormat REAL = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    private final ConfiguracaoPlataforma config;
    private final GeradorIdPedido gerador;
    private final boolean configUnica;
    private final boolean geradorUnico;

    public DemonstracaoE1(ConfiguracaoPlataforma config, GeradorIdPedido gerador,
                          boolean configUnica, boolean geradorUnico) {
        this.config = config;
        this.gerador = gerador;
        this.configUnica = configUnica;
        this.geradorUnico = geradorUnico;
    }

    static Restaurante criarRestaurante() {
        Restaurante restaurante = new Restaurante("R1", "Lanchonete do Vale", "Centro, Ibirama - SC");
        restaurante.adicionarItem(new ItemCardapio("X-Burger", "Pão, hambúrguer, queijo e salada",
                new BigDecimal("24.50"), "Lanches", 15));
        restaurante.adicionarItem(new ItemCardapio("Batata Frita", "Porção de batata frita",
                new BigDecimal("14.00"), "Porções", 10));
        restaurante.adicionarItem(new ItemCardapio("Refrigerante", "Lata de 350 ml",
                new BigDecimal("6.00"), "Bebidas", 0));
        return restaurante;
    }

    static Cliente criarCliente() {
        return new Cliente("C1", "Ana Silva", "(47) 99999-0000", "Rua XV de Novembro, 100");
    }

    public void executar() {
        System.out.println("\n=== RF03 - CONFIGURAÇÕES GLOBAIS (Singleton) ===");
        System.out.println("Taxa de serviço: " + REAL.format(config.getTaxaServico())
                + " | Raio máximo: " + config.getRaioMaximoKm() + " km"
                + " | Taxa de atendimento por telefone: " + REAL.format(config.getTaxaAtendimentoTelefone()));
        System.out.println("Mesma configuração em toda a plataforma: " + configUnica);
        System.out.println("Mesmo gerador de números de pedido: " + geradorUnico);

        System.out.println("\n=== RF01 - RESTAURANTE E CARDÁPIO ===");
        Restaurante restaurante = criarRestaurante();
        ItemCardapio xBurger = restaurante.getCardapio().get(0);
        ItemCardapio refrigerante = restaurante.getCardapio().get(2);
        System.out.println(restaurante.getNome() + " - " + restaurante.getEndereco());
        for (ItemCardapio item : restaurante.getCardapio()) {
            System.out.println("  " + item.getNome() + " (" + item.getCategoria() + ") "
                    + REAL.format(item.getPreco()) + " | " + item.getTempoPreparoMin() + " min");
        }

        System.out.println("\n=== RF02 e RF04 - PEDIDOS POR CANAL (Factory Method) ===");
        Cliente cliente = criarCliente();

        Map<String, PedidoFactory> canais = new LinkedHashMap<>();
        canais.put("Balcão", new PedidoPresencialFactory(gerador, "1"));
        canais.put("Delivery", new PedidoDeliveryFactory(gerador));
        canais.put("App", new PedidoAppFactory(gerador));
        canais.put("Telefone", new PedidoTelefoneFactory(gerador, config));

        Map<String, Pedido> pedidos = new LinkedHashMap<>();
        for (Map.Entry<String, PedidoFactory> canal : canais.entrySet()) {
            Pedido pedido = cliente.fazerPedido(canal.getValue(), restaurante);
            pedido.adicionarItem(xBurger);
            pedido.adicionarItem(refrigerante);
            pedidos.put(canal.getKey(), pedido);
            System.out.println("Pedido " + pedido.getNumero()
                    + " [" + pedido.getCanal() + "] " + pedido.getClass().getSimpleName()
                    + " | Subtotal: " + REAL.format(pedido.getSubtotal())
                    + " | Taxa do canal: " + REAL.format(pedido.getTaxaCanal())
                    + " | Total: " + REAL.format(pedido.calcularTotal())
                    + " | " + pedido.getDetalhesCanal());
        }

        Entregador entregador = new Entregador("E1", "Carlos", "Moto", true);
        entregador.aceitarEntrega(pedidos.get("Delivery"));
        System.out.println("Entregador " + entregador.getNome() + " aceitou o pedido "
                + pedidos.get("Delivery").getNumero());
        try {
            new Entregador("E2", "Marina", "Bicicleta", true).aceitarEntrega(pedidos.get("Balcão"));
        } catch (IllegalStateException e) {
            System.out.println("Entrega recusada: " + e.getMessage());
        }

        System.out.println("\n=== RF05 - PAGAMENTOS (Abstract Factory) ===");
        ServicoPagamento servicoPagFacil = new ServicoPagamento(new PagFacilFactory());
        ServicoPagamento servicoBancoDoVale = new ServicoPagamento(new BancoDoValeFactory());

        Pedido pedidoBalcao = pedidos.get("Balcão");
        Pedido pedidoApp = pedidos.get("App");
        System.out.println(servicoPagFacil.pagar(pedidoBalcao.getNumero(), pedidoBalcao.calcularTotal()));
        System.out.println(servicoBancoDoVale.pagar(pedidoApp.getNumero(), pedidoApp.calcularTotal()));

        BigDecimal valorAlto = new BigDecimal("750.00");
        String numeroDelivery = pedidos.get("Delivery").getNumero();
        System.out.println("Pagamento de " + REAL.format(valorAlto) + " no PagFacil:");
        System.out.println(servicoPagFacil.pagar(numeroDelivery, valorAlto));
        System.out.println("Pagamento de " + REAL.format(valorAlto) + " no BancoDoVale:");
        System.out.println(servicoBancoDoVale.pagar(numeroDelivery, valorAlto));
    }
}
