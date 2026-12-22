package org.example.entendendo_algoritmos_livro;

public class BuscaBinaria {
    public static void main(String[] args) {
        int[] arr = {2,3,6,8,12,22};
        int target = 12;
        System.out.println("Elemento encontrado no index: " + buscaBinaria(arr, target));
    }

    public static int buscaBinaria(int[] vetor, int target){
        int baixo = 0;
        int alto = vetor.length - 1;

        while (baixo <= alto){
            int meio = (alto + baixo) / 2;
            int chute = vetor[meio];

            if (chute == target) return meio;
            if (chute > target) alto = meio - 1;
                // Elimina o meio que por exemplo eh 12
                // Meu chute foi 6 mas meu target eh 12 entao meu chute foi menor que o
                // target entao nao entao eu elimino o meio e tudo que esta a esquerda do meio, por isso o baixo recebe o meio + 1
            else baixo = meio + 1;
        }

        return -1;
    }
}
