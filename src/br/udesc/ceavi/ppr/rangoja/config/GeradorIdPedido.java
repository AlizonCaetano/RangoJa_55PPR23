package br.udesc.ceavi.ppr.rangoja.config;

public class GeradorIdPedido {

    private static final GeradorIdPedido INSTANCIA = new GeradorIdPedido();
    private int contador = 0;

    private GeradorIdPedido() {}

    public static GeradorIdPedido getInstance() { return INSTANCIA; }

    public synchronized String proximoId() {
        contador++;
        return String.format("PED-%06d", contador);
    }
}
