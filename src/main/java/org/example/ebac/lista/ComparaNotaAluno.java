package org.example.ebac.lista;

import java.util.Comparator;

public class ComparaNotaAluno implements Comparator<Aluno> {

    @Override
    public int compare(Aluno o1, Aluno o2) {
        return Integer.compare(o1.getIdade(), o2.getIdade());
    }
}
