package org.example.ebac.lista;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ExemploArrayList {

    public static void main(String[] args) {
        exemploListaSimples();
    }

    public void exemploListaObjetosExterno(){
        System.out.println("********** Exemplo lista de objetos externos **********");
        List<Aluno> listaAlunos = new ArrayList<Aluno>();
        listaAlunos.add(new Aluno("Joselito", "Engenharia de Software", 25));
        listaAlunos.add(new Aluno("Maria", "Engenharia de Software", 22));
        listaAlunos.add(new Aluno("João", "Engenharia de Software", 28));
        listaAlunos.add(new Aluno("Angelica", "Engenharia de Software", 28));
        System.out.println("Lista de alunos:" + listaAlunos);
        Collections.sort(listaAlunos);
        System.out.println("Lista de alunos ordenada:" + listaAlunos);
        System.out.println(" ");

        System.out.println("********** Exemplo lista de objetos externos ordenada por idade **********");
        ComparaNotaAluno comparaNotaAluno = new ComparaNotaAluno();
        Collections.sort(listaAlunos, comparaNotaAluno);
        System.out.println("Lista de alunos ordenada por idade:" + listaAlunos);
        System.out.println(" ");
    }

    public static void exemploNumeros(){
        System.out.println("********** Exemplo lista de números **********");
        List<Integer> listaNumeros = new ArrayList<Integer>();
        listaNumeros.add(10);
        listaNumeros.add(5);
        listaNumeros.add(20);
        Collections.sort(listaNumeros);
        System.out.println(listaNumeros);
        System.out.println(" ");
    }

    public static void exemploListaSimples(){
        System.out.println("********** Exemplo lista simples **********");
        List<Aluno> listaNomes = new ArrayList<Aluno>();
        listaNomes.add(new Aluno("Joselito", "Engenharia de Software", 25));
        listaNomes.add(new Aluno("Maria", "Engenharia de Software", 22));
        listaNomes.add(new Aluno("João", "Engenharia de Software", 28));
        System.out.println("Lista filtrada por J: ");
        listaNomes.stream()
                        .filter(nome -> nome.getNome().startsWith("J"))
                .peek(p -> p.setNome(p.getNome() + " - EBAC"))
                                .forEach(System.out::println);
        System.out.println(listaNomes);
        System.out.println(" ");
    }

    public static void exemploListaSimplesOrdenada(){
        System.out.println("********** Exemplo lista simples ordenada **********");
        List<String> listaNomesOrdenado = new ArrayList<String>();
        listaNomesOrdenado.add("Joselito");
        listaNomesOrdenado.add("Maria");
        listaNomesOrdenado.add("João");
        listaNomesOrdenado.add("Ana Maria");
        Collections.sort(listaNomesOrdenado);
        System.out.println(listaNomesOrdenado);
        System.out.println(" ");
    }
}
