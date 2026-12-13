package br.udesc.ceavi.ppr.rangoja;
public class Entregador {

    private String id;
    private String nome;
    private String veiculo;
    private boolean disponivel;

    public Entregador(String id, String nome, String veiculo, boolean disponivel){
        this.id = id;
        this.nome = nome;
        this.veiculo = veiculo;
        this.disponivel = disponivel;
    }

    public void aceitarEntrega(Pedido pedido){
        pedido.setEntregador(this);
        this.disponivel = false;
    }

    public String getId(){ return id; }
    public String getNome(){ return nome; }
    public String getVeiculo(){ return veiculo; }
    public boolean isDisponivel(){ return disponivel; }

    public void setId(String id){
        this.id = id;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public void setVeiculo(String veiculo){
        this.veiculo = veiculo;
    }
    public void setDisponivel(boolean disponivel){
        this.disponivel = disponivel;
    }

}