package org.example.ebac.interfaces_herancas_compo_agrega.agregacao;

public class Comprador {
    private double verba;
    private String nome;

    public String getNome(){
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getVerba() {
        return verba;
    }

    public void setVerba(double verba) {
        this.verba = verba;
    }
}
