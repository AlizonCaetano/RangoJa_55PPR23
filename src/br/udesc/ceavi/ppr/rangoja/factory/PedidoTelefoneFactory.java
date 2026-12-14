package br.udesc.ceavi.ppr.rangoja.factory;

import br.udesc.ceavi.ppr.rangoja.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.ppr.rangoja.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.rangoja.model.Cliente;
import br.udesc.ceavi.ppr.rangoja.model.Pedido;
import br.udesc.ceavi.ppr.rangoja.model.PedidoTelefone;
import br.udesc.ceavi.ppr.rangoja.model.Restaurante;

public class PedidoTelefoneFactory implements PedidoFactory {

    private final GeradorIdPedido gerador;
    private final ConfiguracaoPlataforma config;

    public PedidoTelefoneFactory(GeradorIdPedido gerador, ConfiguracaoPlataforma config) {
        this.gerador = gerador;
        this.config = config;
    }

    @Override
    public Pedido criarPedido(Cliente cliente, Restaurante restaurante) {
        return new PedidoTelefone(gerador.proximoId(), cliente, restaurante, config.getTaxaAtendimentoTelefone());
    }
}
