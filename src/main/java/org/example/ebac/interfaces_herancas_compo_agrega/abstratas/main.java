package org.example.ebac.interfaces_herancas_compo_agrega.abstratas;

import org.example.ebac.interfaces_herancas_compo_agrega.abstratas.impl.Assalariado;

public class main {

    public static void main(String[] args) {
        Assalariado assalariado = new Assalariado();
        assalariado.setSalario(100d);
        imprimirVencimento(assalariado);
    }

    public static void imprimirVencimento(Empregado empregado) {
        System.out.println(empregado.vencimento());
    }
}
