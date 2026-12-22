package org.example.ebac.interfaces_herancas_compo_agrega.interfaces;

public interface ICaneta {
    void escrever(String texto);
    String getCor();
    void setCor(String cor);

    default void escreverComum(){
        System.out.println("Escrevendo de forma comum...");
    }
}
