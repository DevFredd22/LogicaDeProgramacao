package atvidade3;

import java.util.Scanner;

public class Exercicio_09 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		// Inicialização com extremos para facilitar a comparação
		int maiorPar = Integer.MIN_VALUE;
		int menorImpar = Integer.MAX_VALUE;

		int numero;
		boolean encontrouPar = false;
		boolean encontrouImpar = false;

		System.out.println("Digite números inteiros (0 para sair):");

		while (true) {
			numero = leitor.nextInt();

			if (numero == 0) {
				break;
			}

			// Lógica para PAR
			if (numero % 2 == 0) {
				if (numero > maiorPar) {
					maiorPar = numero;
				}
				encontrouPar = true;
			}
			// Lógica para ÍMPAR
			else {
				if (numero < menorImpar) {
					menorImpar = numero;
				}
				encontrouImpar = true;
			}
		}

		System.out.println("\n--- Resultado ---");

		if (encontrouPar) {
			System.out.println("Maior número par: " + maiorPar);
		} else {
			System.out.println("Nenhum número par foi digitado.");
		}

		if (encontrouImpar) {
			System.out.println("Menor número ímpar: " + menorImpar);
		} else {
			System.out.println("Nenhum número ímpar foi digitado.");
		}

		leitor.close();
	}

}
