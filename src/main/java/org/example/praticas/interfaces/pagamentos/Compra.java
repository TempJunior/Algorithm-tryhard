package org.example.praticas.interfaces.pagamentos;

public class Compra {
    private double valor;
    private Long quantidadeDeItens;

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Long getQuantidadeDeItens() {
        return quantidadeDeItens;
    }

    public void setQuantidadeDeItens(Long quantidadeDeItens) {
        this.quantidadeDeItens = quantidadeDeItens;
    }
}
