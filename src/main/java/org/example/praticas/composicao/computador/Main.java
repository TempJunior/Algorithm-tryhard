package org.example.praticas.composicao.computador;

import org.example.praticas.composicao.computador.factory.ComputadorBasicFactory;
import org.example.praticas.composicao.computador.factory.ComputadorGamerFactory;
import org.example.praticas.composicao.computador.factory.MontaComputadorFactory;
import org.example.praticas.composicao.computador.factory.SistemOperacional;

public class Main {
    public static void main(String[] args) {
        var factory = criarComputador("basic");
        var computador = factory.criar();
        computador.exbibirConfiguracao();
        computador.ligar();
        computador.sistemaOperacional(SistemOperacional.LINUX);
        System.out.println("Factory instaciada: " + factory.getClass().getSimpleName());
        System.out.println("Classe instanciada: " + computador.getClass().getSimpleName());
    }

    public static MontaComputadorFactory criarComputador(String tipo){
        return switch (tipo) {
            case "gamer" -> new ComputadorGamerFactory();
            case "basic" -> new ComputadorBasicFactory();
            default -> throw new IllegalArgumentException("Tipo de computador desconhecido: " + tipo);
        };
    }
}