package br.udesc.ceavi.ppr.rangoja.model;

import br.udesc.ceavi.ppr.rangoja.factory.PedidoFactory;

public class Cliente {

    private String id;
    private String nome;
    private String telefone;
    private String endereco;

    public Cliente(String id, String nome, String telefone, String endereco) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    public Pedido fazerPedido(PedidoFactory factory, String numero, Restaurante restaurante) {
        return factory.criarPedido(this, restaurante, numero);
    }

    public String getId()       { return id; }
    public String getNome()     { return nome; }
    public String getTelefone() { return telefone; }
    public String getEndereco() { return endereco; }

    public void setId(String id)             { this.id = id; }
    public void setNome(String nome)         { this.nome = nome; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
}
