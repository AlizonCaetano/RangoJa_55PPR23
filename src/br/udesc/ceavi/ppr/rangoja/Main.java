package br.udesc.ceavi.ppr.rangoja;

import java.math.BigDecimal;
import java.util.List;

public class Main {

    public static void main(String[] args){
        System.out.println("Olá, RangoJá!");

        Restaurante restaurante = new Restaurante("R1", "Lanchonete do Vale", "Centro, Ibirama - SC");
        ItemCardapio xBurguer = new ItemCardapio(
                "X-Burguer",
                "Pão, hambúrguer, queijo e salada",
                new BigDecimal("24.50"),
                "Lanches",
                15
        );
        restaurante.adicionarItem(xBurguer);

        Cliente cliente = new Cliente("C1", "Ana Silva", "(47) 99999-0000", "Rua XV de Novembro, 100");
        Pedido pedido = cliente.fazerPedido("PED-000001", restaurante, List.of(xBurguer));

        Entregador entregador = new Entregador("E1", "Carlos", "Moto", true);
        entregador.aceitarEntrega(pedido);

        System.out.println("Pedido " + pedido.getNumero() + " | Subtotal: R$ " + pedido.getSubtotal());
    }
}
