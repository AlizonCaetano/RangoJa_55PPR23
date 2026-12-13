package br.udesc.ceavi.ppr.rangoja;

import br.udesc.ceavi.ppr.rangoja.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.ppr.rangoja.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.rangoja.factory.PedidoAppFactory;
import br.udesc.ceavi.ppr.rangoja.factory.PedidoDeliveryFactory;
import br.udesc.ceavi.ppr.rangoja.factory.PedidoFactory;
import br.udesc.ceavi.ppr.rangoja.factory.PedidoPresencialFactory;
import br.udesc.ceavi.ppr.rangoja.model.*;
import br.udesc.ceavi.ppr.rangoja.pagamento.PagamentoFactory;
import br.udesc.ceavi.ppr.rangoja.pagamento.PagFacilFactory;
import br.udesc.ceavi.ppr.rangoja.pagamento.BancoDoValeFactory;
import br.udesc.ceavi.ppr.rangoja.pagamento.ServicoPagamento;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class Main {

    private static final NumberFormat REAL = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    public static void main(String[] args) {
        System.out.println("Olá, RangoJá!");

        ConfiguracaoPlataforma config = ConfiguracaoPlataforma.getInstance();
        GeradorIdPedido gerador = GeradorIdPedido.getInstance();
        System.out.println("Taxa de serviço: " + REAL.format(config.getTaxaServico())
                + " | Raio máximo: " + config.getRaioMaximoKm() + " km");

        Restaurante restaurante = new Restaurante("R1", "Lanchonete do Vale", "Centro, Ibirama - SC");
        ItemCardapio xBurger = new ItemCardapio(
                "X-Burger",
                "Pão, hambúrguer, queijo e salada",
                new BigDecimal("24.50"),
                "Lanches",
                15
        );
        restaurante.adicionarItem(xBurger);

        Cliente cliente = new Cliente("C1", "Ana Silva", "(47) 99999-0000", "Rua XV de Novembro, 100");

        // Pedido presencial
        PedidoFactory presencialFactory = new PedidoPresencialFactory();
        Pedido pedidoPresencial = cliente.fazerPedido(presencialFactory, gerador.proximoId(), restaurante);
        pedidoPresencial.adicionarItem(xBurger);
        System.out.println("Pedido " + pedidoPresencial.getNumero()
                + " [" + pedidoPresencial.getCanal() + "]"
                + " | Subtotal: " + REAL.format(pedidoPresencial.getSubtotal()));

        // Pedido delivery
        PedidoFactory deliveryFactory = new PedidoDeliveryFactory();
        Pedido pedidoDelivery = cliente.fazerPedido(deliveryFactory, gerador.proximoId(), restaurante);
        pedidoDelivery.adicionarItem(xBurger);
        Entregador entregador = new Entregador("E1", "Carlos", "Moto", true);
        entregador.aceitarEntrega(pedidoDelivery);
        System.out.println("Pedido " + pedidoDelivery.getNumero()
                + " [" + pedidoDelivery.getCanal() + "]"
                + " | Subtotal: " + REAL.format(pedidoDelivery.getSubtotal()));

        // Pedido app
        PedidoFactory appFactory = new PedidoAppFactory();
        PedidoApp pedidoApp = (PedidoApp) cliente.fazerPedido(appFactory, gerador.proximoId(), restaurante);
        pedidoApp.adicionarItem(xBurger);
        System.out.println("Pedido " + pedidoApp.getNumero()
                + " [" + pedidoApp.getCanal() + "]"
                + " | Rastreamento: " + pedidoApp.gerarRastreamento()
                + " | Subtotal: " + REAL.format(pedidoApp.getSubtotal()));
        
        
        
        System.out.println("\n=== RF05 - PAGAMENTOS ===");

        PagamentoFactory pagFacil = new PagFacilFactory();
        PagamentoFactory bancoDoVale = new BancoDoValeFactory();

        ServicoPagamento servicoPagFacil = new ServicoPagamento(pagFacil);
        ServicoPagamento servicoBancoDoVale = new ServicoPagamento(bancoDoVale);

        System.out.println(servicoPagFacil.pagar(
                pedidoPresencial.getNumero(), pedidoPresencial.getSubtotal()));

        System.out.println(servicoBancoDoVale.pagar(
                pedidoApp.getNumero(), pedidoApp.getSubtotal()));

        // Teste de recusa pelo antifraude
        System.out.println(servicoPagFacil.pagar(
                pedidoDelivery.getNumero(), new BigDecimal("750.00")));        
    }
}
