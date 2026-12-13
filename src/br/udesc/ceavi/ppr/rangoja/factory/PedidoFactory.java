package br.udesc.ceavi.ppr.rangoja.factory;

import br.udesc.ceavi.ppr.rangoja.model.Cliente;
import br.udesc.ceavi.ppr.rangoja.model.Pedido;
import br.udesc.ceavi.ppr.rangoja.model.Restaurante;

public interface PedidoFactory {
    Pedido criarPedido(Cliente cliente, Restaurante restaurante, String numero);
}
