package org.example.praticas.interfaces.pagamentos.impl;

import org.example.praticas.interfaces.pagamentos.IPagamento;

public class PagamentoPixImpl implements IPagamento {
    @Override
    public double processarPagamento(Double valor) {
        if (valor <= 0) {
            try {
                throw new IllegalAccessException("Valor deve ser maior que zero");
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
        double valorComDesconto = valor * 5 / 100;
        return valor - valorComDesconto; // Simula um desconto de 5% para pagamento via Pix
    }
}
