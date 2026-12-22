package org.example.ebac.interfaces_herancas_compo_agrega.agregacao;

public class Produto {
    private Double preco;
    private String nome;
    private Long codigo;

    public void vendido(){

    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

}
