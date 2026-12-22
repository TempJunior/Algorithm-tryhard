package org.example.praticas.composicao.computador.components;

public class MemoriaRam {
    private Long capacidade;
    private String marca;

    public MemoriaRam(Long capacidade, String marca) {
        this.capacidade = capacidade;
        this.marca = marca;
    }

    public Long getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(Long capacidade) {
        this.capacidade = capacidade;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
}
