package org.example.ebac.interfaces_herancas_compo_agrega.abstratas.impl;

import org.example.ebac.interfaces_herancas_compo_agrega.abstratas.Empregado;

public class Comissionado extends Empregado {
    private double totalVendas;
    private double taxaComissao;

    @Override
    public double vencimento() {
        return this.totalVendas * this.taxaComissao;
    }

    public double getTaxaComissao() {
        return taxaComissao;
    }

    public void setTaxaComissao(double taxaComissao) {
        this.taxaComissao = taxaComissao;
    }

    public double getTotalVendas() {
        return totalVendas;
    }

    public void setTotalVendas(double totalVendas) {
        this.totalVendas = totalVendas;
    }
}
