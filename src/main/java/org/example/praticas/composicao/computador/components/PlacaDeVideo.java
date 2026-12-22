package org.example.praticas.composicao.computador.components;

public class PlacaDeVideo {
    private String marca;
    private String modelo; // Exemplo: "RTX 3080", "RX 6800 XT", etc.

    public PlacaDeVideo(String marca, String modelo) {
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
