package org.example.ebac.interfaces_herancas_compo_agrega.composicao;

public class Poupanca {
    private Banco banco;
    private Double saldo;

    public void deposita(Double valor){
        this.saldo += valor;
    }

    public void sacar(Double valor){
        if (valor <= 0) System.out.println("Nao eh possivel sacar um valor menor ou igual a zero");
        else if (valor > saldo) System.out.println("Saldo insuficiente");
        else this.saldo -= valor;
    }

    public Banco getBanco() {
        return banco;
    }

    public void setBanco(Banco banco) {
        this.banco = banco;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }
}
