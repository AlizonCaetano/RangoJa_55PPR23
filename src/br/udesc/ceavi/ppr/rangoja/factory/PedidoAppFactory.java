package br.udesc.ceavi.ppr.rangoja.factory;

import br.udesc.ceavi.ppr.rangoja.model.Cliente;
import br.udesc.ceavi.ppr.rangoja.model.Pedido;
import br.udesc.ceavi.ppr.rangoja.model.PedidoApp;
import br.udesc.ceavi.ppr.rangoja.model.Restaurante;

public class PedidoAppFactory implements PedidoFactory {

    @Override
    public Pedido criarPedido(Cliente cliente, Restaurante restaurante, String numero) {
        return new PedidoApp(numero, cliente, restaurante);
    }
}
