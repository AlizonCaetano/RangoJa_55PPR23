package br.udesc.ceavi.ppr.rangoja.model;

import java.math.BigDecimal;

public class ItemCardapio {

    private String nome;
    private String descricao;
    private BigDecimal preco;
    private String categoria;
    private int tempoPreparoMin;

    public ItemCardapio(String nome, String descricao, BigDecimal preco, String categoria, int tempoPreparoMin) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.tempoPreparoMin = tempoPreparoMin;
    }

    public String getNome()            { return nome; }
    public String getDescricao()       { return descricao; }
    public BigDecimal getPreco()       { return preco; }
    public String getCategoria()       { return categoria; }
    public int getTempoPreparoMin()    { return tempoPreparoMin; }

    public void setNome(String nome)                    { this.nome = nome; }
    public void setDescricao(String descricao)          { this.descricao = descricao; }
    public void setPreco(BigDecimal preco)              { this.preco = preco; }
    public void setCategoria(String categoria)          { this.categoria = categoria; }
    public void setTempoPreparoMin(int tempoPreparoMin) { this.tempoPreparoMin = tempoPreparoMin; }
}
