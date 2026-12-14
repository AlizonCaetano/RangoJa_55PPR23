package br.udesc.ceavi.ppr.rangoja.model;

import java.math.BigDecimal;

public class PedidoTelefone extends Pedido {

    private BigDecimal taxaAtendimento;

    public PedidoTelefone(String numero, Cliente cliente, Restaurante restaurante, BigDecimal taxaAtendimento) {
        super(numero, cliente, restaurante, "TELEFONE");
        this.taxaAtendimento = taxaAtendimento;
    }

    @Override
    public BigDecimal getTaxaCanal() {
        return taxaAtendimento;
    }

    @Override
    public String getDetalhesCanal() {
        return "Pedido por telefone: " + cliente.getTelefone();
    }

    public BigDecimal getTaxaAtendimento() { return taxaAtendimento; }
}
