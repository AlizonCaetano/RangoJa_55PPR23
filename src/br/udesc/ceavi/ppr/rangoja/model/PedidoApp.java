package br.udesc.ceavi.ppr.rangoja.model;

import java.util.UUID;

public class PedidoApp extends Pedido {

    private String codigoRastreamento;

    public PedidoApp(String numero, Cliente cliente, Restaurante restaurante) {
        super(numero, cliente, restaurante, "APP");
    }

    public String gerarRastreamento() {
        this.codigoRastreamento = "TRACK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return this.codigoRastreamento;
    }

    @Override
    public String getDetalhesCanal() {
        return "Rastreamento: " + codigoRastreamento;
    }

    public String getCodigoRastreamento() { return codigoRastreamento; }
}
