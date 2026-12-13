package br.udesc.ceavi.ppr.rangoja;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private String numero;
    private Cliente cliente;
    private Restaurante restaurante;
    private Entregador entregador;
    private List<ItemCardapio> itens;
    private BigDecimal subtotal;
    private String status;

    public Pedido(String numero, Cliente cliente, Restaurante restaurante){
        this.numero = numero;
        this.cliente = cliente;
        this.restaurante = restaurante;
        this.itens = new ArrayList<>();
        this.subtotal = BigDecimal.ZERO;
        this.status = "RECEBIDO";
    }

    public void adicionarItem(ItemCardapio item){
        this.itens.add(item);
        calcularSubtotal();
    }

    public BigDecimal calcularSubtotal(){
        BigDecimal soma = BigDecimal.ZERO;
        for (ItemCardapio item : itens) {
            if (item.getPreco() != null) {
                soma = soma.add(item.getPreco());
            }
        }
        this.subtotal = soma;
        return this.subtotal;
    }

    public String getNumero(){ return numero; }
    public Cliente getCliente(){ return cliente; }
    public Restaurante getRestaurante(){ return restaurante; }
    public Entregador getEntregador(){ return entregador; }
    public List<ItemCardapio> getItens(){ return itens; }
    public BigDecimal getSubtotal(){ return subtotal; }
    public String getStatus(){ return status; }

    public void setNumero(String numero){
        this.numero = numero;
    }
    public void setCliente(Cliente cliente){
        this.cliente = cliente;
    }
    public void setRestaurante(Restaurante restaurante){
        this.restaurante = restaurante;
    }
    public void setEntregador(Entregador entregador){
        this.entregador = entregador;
    }
    public void setItens(List<ItemCardapio> itens){
        this.itens = itens;
    }
    public void setSubtotal(BigDecimal subtotal){
        this.subtotal = subtotal;
    }
    public void setStatus(String status){
        this.status = status;
    }

}