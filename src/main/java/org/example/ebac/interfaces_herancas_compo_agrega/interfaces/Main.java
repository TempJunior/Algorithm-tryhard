package org.example.ebac.interfaces_herancas_compo_agrega.interfaces;

import org.example.ebac.interfaces_herancas_compo_agrega.interfaces.impl.CanetaEsferografica;

public class Main {
    public static void main(String[] args) {
        ICaneta caneta = new CanetaEsferografica();
        caneta.setCor("Azul");
        caneta.escrever("Olá, mundo!");
        caneta.escreverComum();
    }
}
