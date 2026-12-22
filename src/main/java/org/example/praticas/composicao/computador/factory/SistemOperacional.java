package org.example.praticas.composicao.computador.factory;

public enum SistemOperacional {
    WINDOWS("Windows"),
    LINUX("Linux"),
    MACOS("MacOS");

    private String nome;

    SistemOperacional(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
