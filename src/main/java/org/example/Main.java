package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println(teste("Marcio Douglas", 16L));
    }

    public static String teste(String nome, Long idade){
        if (idade < 18){
            return "Infelizmente " + nome + " eh menor de idade.";
        }
        else {
            return "Muito bem " + nome + " voce ja pode tomar uma cerveja";
        }
    }
}