package atvidade3;

import java.util.Scanner;

public class Exercicio_02 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		// Inicializamos o maior com o menor valor possível e o menor com o maior valor
		// possível
		int maior = Integer.MIN_VALUE;
		int menor = Integer.MAX_VALUE;
		int numero;
		int contador = 0;

		System.out.println("Digite números inteiros (digite um NEGATIVO para sair):");

		while (true) {
			numero = leitor.nextInt();

			// Condição de parada: número negativo
			if (numero < 0) {
				break;
			}

			// Verifica se é o maior
			if (numero > maior) {
				maior = numero;
			}

			// Verifica se é o menor
			if (numero < menor) {
				menor = numero;
			}

			contador++;
		}

		if (contador > 0) {
			System.out.println("\n--- Resultados ---");
			System.out.println("Maior número digitado: " + maior);
			System.out.println("Menor número digitado: " + menor);
		} else {
			System.out.println("Nenhum número positivo foi digitado.");
		}

		leitor.close();

	}

}
