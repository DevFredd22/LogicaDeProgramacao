package atvidade3;

import java.util.Scanner;

public class Exercicio_15 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		int contador = 0;
		int numero;

		System.out.println("Digite números inteiros (digite 0 para encerrar):");

		while (true) {
			numero = leitor.nextInt();

			// Condição de parada
			if (numero == 0) {
				break;
			}

			// Verifica se o número é estritamente maior que 100
			if (numero > 100) {
				contador++;
			}
		}

		System.out.println("\nQuantidade de números maiores que 100: " + contador);

		leitor.close();
	}
}
