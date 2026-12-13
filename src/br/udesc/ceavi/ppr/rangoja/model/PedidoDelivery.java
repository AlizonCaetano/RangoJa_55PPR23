package br.udesc.ceavi.ppr.rangoja.model;

import java.math.BigDecimal;

public class PedidoDelivery extends Pedido {

    private String enderecoEntrega;
    private BigDecimal taxaEntrega;

    public PedidoDelivery(String numero, Cliente cliente, Restaurante restaurante, String enderecoEntrega) {
        super(numero, cliente, restaurante, "DELIVERY");
        this.enderecoEntrega = enderecoEntrega;
        this.taxaEntrega = BigDecimal.ZERO;
    }

    public void atribuirEntregador(Entregador entregador) {
        this.entregador = entregador;
        entregador.setDisponivel(false);
    }

    public BigDecimal calcularTotal() {
        return calcularSubtotal().add(taxaEntrega);
    }

    public String getEnderecoEntrega()           { return enderecoEntrega; }
    public BigDecimal getTaxaEntrega()           { return taxaEntrega; }
    public void setEnderecoEntrega(String e)     { this.enderecoEntrega = e; }
    public void setTaxaEntrega(BigDecimal taxa)  { this.taxaEntrega = taxa; }
}
