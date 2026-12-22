package org.example.ebac.interfaces_herancas_compo_agrega.abstratas.impl;

import org.example.ebac.interfaces_herancas_compo_agrega.abstratas.Empregado;

public class Horista extends Empregado {
    private double precoHora;
    private double horasTrabalhadas;

    @Override
    public double vencimento() {
        return this.precoHora * this.horasTrabalhadas;
    }

    public double getPrecoHora() {
        return precoHora;
    }

    public void setPrecoHora(double precoHora) {
        this.precoHora = precoHora;
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(double horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }
}
