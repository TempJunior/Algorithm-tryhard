package org.example.praticas.composicao.computador.factory;

public interface IComputador {
    void exbibirConfiguracao();
    void ligar();
    void desligar();
    void sistemaOperacional(SistemOperacional sistemOperacional);
}
