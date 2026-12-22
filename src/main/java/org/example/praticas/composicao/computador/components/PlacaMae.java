package org.example.praticas.composicao.computador.components;

public class PlacaMae {
    private String marca;
    private String modelo; // Exemplo: "Z490", "B550", etc.
    private String tipo; // Exemplo: "ATX", "Micro-ATX", "Mini-ITX", etc.

    public PlacaMae(String marca, String modelo, String tipo) {
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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
