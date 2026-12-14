package br.udesc.ceavi.ppr.rangoja.factory;

import br.udesc.ceavi.ppr.rangoja.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.rangoja.model.Cliente;
import br.udesc.ceavi.ppr.rangoja.model.Pedido;
import br.udesc.ceavi.ppr.rangoja.model.PedidoDelivery;
import br.udesc.ceavi.ppr.rangoja.model.Restaurante;

public class PedidoDeliveryFactory implements PedidoFactory {

    private final GeradorIdPedido gerador;

    public PedidoDeliveryFactory(GeradorIdPedido gerador) {
        this.gerador = gerador;
    }

    @Override
    public Pedido criarPedido(Cliente cliente, Restaurante restaurante) {
        return new PedidoDelivery(gerador.proximoId(), cliente, restaurante, cliente.getEndereco());
    }
}
