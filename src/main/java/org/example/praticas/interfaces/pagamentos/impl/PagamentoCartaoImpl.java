package org.example.praticas.interfaces.pagamentos.impl;

import org.example.praticas.interfaces.pagamentos.IPagamento;

public class PagamentoCartaoImpl implements IPagamento {
    @Override
    public double processarPagamento(Double valor) {
        if (valor <= 0) {
            try {
                throw new IllegalAccessException("Valor deve ser maior que zero");
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }

        return valor * 1.02; // Simula uma taxa de 2% para pagamento com cartão
    }
}
