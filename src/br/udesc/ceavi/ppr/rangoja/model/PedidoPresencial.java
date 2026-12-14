package br.udesc.ceavi.ppr.rangoja.model;

public class PedidoPresencial extends Pedido {

    private String mesa;

    public PedidoPresencial(String numero, Cliente cliente, Restaurante restaurante, String mesa) {
        super(numero, cliente, restaurante, "PRESENCIAL");
        this.mesa = mesa;
    }

    public void confirmar() {
        this.status = "CONFIRMADO";
    }

    @Override
    public boolean permiteEntrega() {
        return false;
    }

    @Override
    public String getDetalhesCanal() {
        return "Mesa: " + mesa;
    }

    public String getMesa()       { return mesa; }
    public void setMesa(String m) { this.mesa = m; }
}
