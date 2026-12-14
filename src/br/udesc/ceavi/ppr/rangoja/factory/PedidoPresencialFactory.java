package br.udesc.ceavi.ppr.rangoja.factory;

import br.udesc.ceavi.ppr.rangoja.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.rangoja.model.Cliente;
import br.udesc.ceavi.ppr.rangoja.model.Pedido;
import br.udesc.ceavi.ppr.rangoja.model.PedidoPresencial;
import br.udesc.ceavi.ppr.rangoja.model.Restaurante;

public class PedidoPresencialFactory implements PedidoFactory {

    private final GeradorIdPedido gerador;
    private final String mesa;

    public PedidoPresencialFactory(GeradorIdPedido gerador, String mesa) {
        this.gerador = gerador;
        this.mesa = mesa;
    }

    @Override
    public Pedido criarPedido(Cliente cliente, Restaurante restaurante) {
        return new PedidoPresencial(gerador.proximoId(), cliente, restaurante, mesa);
    }
}
