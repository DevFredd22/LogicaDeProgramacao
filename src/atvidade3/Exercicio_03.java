package atvidade3;

import java.util.Scanner;

public class Exercicio_03 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		int pares = 0, impares = 0, positivos = 0, negativos = 0;
		int numero;

		System.out.println("Digite números inteiros (digite 0 para encerrar):");

		while (true) {
			numero = leitor.nextInt();

			if (numero == 0) {
				break;
			}

			// Verificação de Par ou Ímpar
			if (numero % 2 == 0) {
				pares++;
			} else {
				impares++;
			}

			// Verificação de Positivo ou Negativo
			if (numero > 0) {
				positivos++;
			} else if (numero < 0) {
				negativos++;
			}
		}

		System.out.println("\n--- Estatísticas ---");
		System.out.println("Pares: " + pares);
		System.out.println("Ímpares: " + impares);
		System.out.println("Positivos: " + positivos);
		System.out.println("Negativos: " + negativos);

		leitor.close();

	}

}
