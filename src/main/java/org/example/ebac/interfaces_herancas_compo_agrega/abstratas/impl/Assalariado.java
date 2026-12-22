package org.example.ebac.interfaces_herancas_compo_agrega.abstratas.impl;

import org.example.ebac.interfaces_herancas_compo_agrega.abstratas.Empregado;

public class Assalariado extends Empregado {
    private double salario;

    @Override
    public double vencimento() {
        return getSalario();
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
