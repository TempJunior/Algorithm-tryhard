package org.example.ebac.interfaces_herancas_compo_agrega.interfaces.impl;

import org.example.ebac.interfaces_herancas_compo_agrega.interfaces.ICaneta;

public class Lapis implements ICaneta {
    private String cor;

    @Override
    public void escrever(String texto) {
        System.out.println("Escrevendo com lápis..." + texto);
    }

    @Override
    public String getCor() {
        return this.cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }
}
