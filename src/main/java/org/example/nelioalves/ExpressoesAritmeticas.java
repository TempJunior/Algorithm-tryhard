package org.example.nelioalves;

public class ExpressoesAritmeticas {
	public static void main(String[] args) {
		System.out.println("Valor resultado da soma: " + resultadoSoma(2, 6, 3));
		System.out.println("Valor resultado da potencializacao: " + potencializacao(2, 3, 4));
	}
	
	
	public static int resultadoSoma(int valor1, int valor2, int multiplicador) {
		return valor1 * valor2 / multiplicador; 
	}
	
	public static int potencializacao(int valor1, int valor2, int multiplicador) {
		return valor1 * (int) Math.pow(valor2, multiplicador);
	}

}
