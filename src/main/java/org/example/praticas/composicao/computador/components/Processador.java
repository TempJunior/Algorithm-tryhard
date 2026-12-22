package org.example.praticas.composicao.computador.components;

public class Processador {
    private String marca;
    private String modelo; // Exemplo: "Intel Core i7-11700K", "AMD Ryzen 9 5900X", etc.

    public Processador(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
}
