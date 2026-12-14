package br.udesc.ceavi.ppr.rangoja.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public abstract class Pedido {

    protected String numero;
    protected Cliente cliente;
    protected Restaurante restaurante;
    protected Entregador entregador;
    protected List<ItemCardapio> itens;
    protected BigDecimal subtotal;
    protected String status;
    protected String canal;

    public Pedido(String numero, Cliente cliente, Restaurante restaurante, String canal) {
        this.numero = numero;
        this.cliente = cliente;
        this.restaurante = restaurante;
        this.canal = canal;
        this.itens = new ArrayList<>();
        this.subtotal = BigDecimal.ZERO;
        this.status = "RECEBIDO";
    }

    public void adicionarItem(ItemCardapio item) {
        this.itens.add(item);
        calcularSubtotal();
    }

    public BigDecimal calcularSubtotal() {
        BigDecimal soma = BigDecimal.ZERO;
        for (ItemCardapio item : itens) {
            if (item.getPreco() != null) {
                soma = soma.add(item.getPreco());
            }
        }
        this.subtotal = soma;
        return this.subtotal;
    }

    public BigDecimal calcularTotal() {
        return calcularSubtotal().add(getTaxaCanal());
    }

    public BigDecimal getTaxaCanal() {
        return BigDecimal.ZERO;
    }

    public boolean permiteEntrega() {
        return true;
    }

    public abstract String getDetalhesCanal();

    public String getNumero()            { return numero; }
    public Cliente getCliente()          { return cliente; }
    public Restaurante getRestaurante()  { return restaurante; }
    public Entregador getEntregador()    { return entregador; }
    public List<ItemCardapio> getItens() { return itens; }
    public BigDecimal getSubtotal()      { return subtotal; }
    public String getStatus()            { return status; }
    public String getCanal()             { return canal; }

    public void setEntregador(Entregador entregador) { this.entregador = entregador; }
    public void setStatus(String status)             { this.status = status; }
}
