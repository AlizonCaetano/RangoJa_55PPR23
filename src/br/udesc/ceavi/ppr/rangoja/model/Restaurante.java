package br.udesc.ceavi.ppr.rangoja.model;

import java.util.ArrayList;
import java.util.List;

public class Restaurante {

    private String id;
    private String nome;
    private String endereco;
    private List<ItemCardapio> cardapio;

    public Restaurante(String id, String nome, String endereco) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
        this.cardapio = new ArrayList<>();
    }

    public void adicionarItem(ItemCardapio item) {
        this.cardapio.add(item);
    }

    public String getId()                      { return id; }
    public String getNome()                    { return nome; }
    public String getEndereco()                { return endereco; }
    public List<ItemCardapio> getCardapio()    { return cardapio; }

    public void setId(String id)                        { this.id = id; }
    public void setNome(String nome)                    { this.nome = nome; }
    public void setEndereco(String endereco)            { this.endereco = endereco; }
    public void setCardapio(List<ItemCardapio> cardapio){ this.cardapio = cardapio; }
}
