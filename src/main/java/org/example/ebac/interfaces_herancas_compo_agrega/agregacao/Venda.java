package org.example.ebac.interfaces_herancas_compo_agrega.agregacao;

import java.util.ArrayList;
import java.util.List;

public class Venda {

    private Comprador comprador;
    private Vendedor vendedor;
    private Produto produto;
    private List<Produto> produtos;

    public void add(Produto produto){
        this.produtos.add(produto);
    }

    public void concretizarVenda(){
        System.out.println("Venda concretizada com sucesso para o comprador: "
        + this.comprador.getNome());
        System.out.println("Os produtos: ");
        for (Produto produto : produtos) {
            System.out.println(produto.getNome() + " - R$ " + produto.getPreco());
        }

        System.out.println("Valor total: R$ " + this.produtos.stream().mapToDouble(Produto::getPreco).sum());
    }

    public void cancelarVenda(){

    }

    public Venda(){
        this.produtos = new ArrayList<>();
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public Comprador getComprador() {
        return comprador;
    }

    public void setComprador(Comprador comprador) {
        this.comprador = comprador;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }

    public void setVendedor(Vendedor vendedor) {
        this.vendedor = vendedor;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }
}
