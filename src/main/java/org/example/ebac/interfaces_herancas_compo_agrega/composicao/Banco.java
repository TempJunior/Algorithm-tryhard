package org.example.ebac.interfaces_herancas_compo_agrega.composicao;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Banco {
    private Long codigo;
    private String nome;
    private Set<ContaCorrente> contasCorrentes;
    private Set<Poupanca> poupancas;

    public Banco (){
        this.contasCorrentes = new HashSet<>();
        this.poupancas = new HashSet<>();
    }

    public void add(ContaCorrente conta){
        this.contasCorrentes.add(conta);
    }

    public void add(Poupanca poupanca){
        this.poupancas.add(poupanca);
    }

    public void iniciarBanco(){}

    public void abrirConta(ContaCorrente conta){
        this.contasCorrentes.add(conta);
    }

    public void abrirPoupanca(Poupanca poupanca){
        this.poupancas.add(poupanca);
    }

    public void falencia(){
        contasCorrentes = null;
        poupancas = null;
    }

    public Set<ContaCorrente> getContasCorrentes() {
        return contasCorrentes;
    }

    public Set<Poupanca> getPoupancas() {
        return poupancas;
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
