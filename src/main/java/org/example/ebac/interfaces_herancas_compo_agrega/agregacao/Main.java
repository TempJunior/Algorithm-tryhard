package org.example.ebac.interfaces_herancas_compo_agrega.agregacao;

public class Main {
    public static void main(String[] args) {
        Produto produtoNote = criarProduto(1L, "Notebook", 5000d);
        Produto produtoMouse = criarProduto(2L, "Mouse", 200d);
        Produto produtoTeclado = criarProduto(3L, "Teclado", 300d);

        Vendedor vendedor = criarVendedor(10d, "João");
        Vendedor vendedor2 = criarVendedor(15d, "Maria");

        Comprador comprador = criarComprador(10000d, "Juninho Grau");

        Venda venda = new Venda();
        venda.setComprador(comprador);
        venda.setVendedor(vendedor);
        venda.add(produtoNote);
        venda.add(produtoMouse);
        venda.add(produtoTeclado);
        venda.concretizarVenda();
    }

    private static Comprador criarComprador(double v, String nome) {
        Comprador comprador = new Comprador();
        comprador.setVerba(v);
        comprador.setNome(nome);
        return comprador;
    }

    private static Produto criarProduto(Long codigo, String nome, double preco) {
        Produto produto = new Produto();
        produto.setCodigo(codigo);
        produto.setNome(nome);
        produto.setPreco(preco);
        return produto;
    }

    private static Vendedor criarVendedor(double comissao, String nome) {
        Vendedor vendedor = new Vendedor();
        vendedor.setComissao(comissao);
        vendedor.setNome(nome);
        return vendedor;
    }
}
