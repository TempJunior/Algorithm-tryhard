package org.example.praticas.interfaces.pagamentos;

import org.example.praticas.interfaces.pagamentos.impl.PagamentoCartaoImpl;
import org.example.praticas.interfaces.pagamentos.impl.PagamentoPixImpl;

public class ProcessadorDeVendas {
    public static IPagamento finalizarVenda(String tipoPagamento) {
        if (tipoPagamento == null) {
            System.out.println("Tipo de pagamento, compra ou implementação de pagamento não pode ser nulo.");
            return null;
        }

        return switch (tipoPagamento) {
            case "pix" -> new PagamentoPixImpl();
            case "cartao" -> new PagamentoCartaoImpl();
            default -> throw new IllegalArgumentException("Tipo de pagamento não suportado: " + tipoPagamento);
        };
    }

    public static void main(String[] args) {
        Compra compra = new Compra();
        compra.setValor(100.0);
        compra.setQuantidadeDeItens(2L);

        var tipoPagamento = finalizarVenda("cartao");
        if (tipoPagamento != null) {
            var valorPagamento = tipoPagamento.processarPagamento(compra.getValor());
            System.out.println("Valor a ser pago: " + valorPagamento);
            System.out.println("Classe do processador de pagamento: " + tipoPagamento.getClass().getSimpleName());
        }
    }
}
