package atvidade3;

import java.util.Scanner;

public class Exercicio_13 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		int somaPares = 0, contPares = 0;
		int somaImpares = 0, contImpares = 0;
		int numero;

		System.out.println("Digite números inteiros (0 para sair):");

		while (true) {
			numero = leitor.nextInt();

			if (numero == 0) {
				break;
			}

			if (numero % 2 == 0) {
				somaPares += numero;
				contPares++;
			} else {
				somaImpares += numero;
				contImpares++;
			}
		}

		System.out.println("\n--- Resultados ---");

		// Cálculo da média dos pares
		if (contPares > 0) {
			double mediaPares = (double) somaPares / contPares;
			System.out.printf("Média dos números PARES: %.2f\n", mediaPares);
		} else {
			System.out.println("Nenhum número par foi digitado.");
		}

		// Cálculo da média dos ímpares
		if (contImpares > 0) {
			double mediaImpares = (double) somaImpares / contImpares;
			System.out.printf("Média dos números ÍMPARES: %.2f\n", mediaImpares);
		} else {
			System.out.println("Nenhum número ímpar foi digitado.");
		}

		leitor.close();

	}

}
