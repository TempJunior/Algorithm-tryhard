package org.example.ebac.interfaces_herancas_compo_agrega.composicao;

public class Main {

    public static void main(String[] args) {
        Banco banco = new Banco();
        banco.setCodigo(10L);
        banco.setNome("Banco do Brasil");

        ContaCorrente contaCorrente = new ContaCorrente();
        contaCorrente.setBanco(banco);
        contaCorrente.setChequeEspecial(1000d);
        contaCorrente.setSaldo(5000d);

        Poupanca poupanca = new Poupanca();
        poupanca.setBanco(banco);
        poupanca.setSaldo(10000d);

        banco.abrirConta(contaCorrente);
        banco.abrirPoupanca(poupanca);
    }
}
