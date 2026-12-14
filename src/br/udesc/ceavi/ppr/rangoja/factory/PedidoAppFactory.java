package br.udesc.ceavi.ppr.rangoja.factory;

import br.udesc.ceavi.ppr.rangoja.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.rangoja.model.Cliente;
import br.udesc.ceavi.ppr.rangoja.model.Pedido;
import br.udesc.ceavi.ppr.rangoja.model.PedidoApp;
import br.udesc.ceavi.ppr.rangoja.model.Restaurante;

public class PedidoAppFactory implements PedidoFactory {

    private final GeradorIdPedido gerador;

    public PedidoAppFactory(GeradorIdPedido gerador) {
        this.gerador = gerador;
    }

    @Override
    public Pedido criarPedido(Cliente cliente, Restaurante restaurante) {
        PedidoApp pedido = new PedidoApp(gerador.proximoId(), cliente, restaurante);
        pedido.gerarRastreamento();
        return pedido;
    }
}
