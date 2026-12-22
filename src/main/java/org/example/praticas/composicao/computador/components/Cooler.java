package org.example.praticas.composicao.computador.components;

public class Cooler {
    private String marca;
    private ModeloCooler modelo;

    public Cooler(String marca, ModeloCooler modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public ModeloCooler getModelo() {
        return modelo;
    }

    public void setModelo(ModeloCooler modelo) {
        this.modelo = modelo;
    }
}
