package atvidade3;

import java.util.Scanner;

public class Exercicio_19 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		double maior = Double.MIN_VALUE;
		double menor = Double.MAX_VALUE;
		double somaAlturas = 0;
		int contador = 0;
		double altura;

		System.out.println("--- Analisador de Alturas ---");
		System.out.println("Digite as alturas (ex: 1,75). Digite 0 para encerrar:");

		while (true) {
			System.out.print("Altura: ");
			altura = leitor.nextDouble();

			// Condição de parada
			if (altura == 0) {
				break;
			}

			// Validação: ignorar alturas impossíveis ou negativas
			if (altura > 0 && altura < 3.0) {
				// Verifica maior
				if (altura > maior) {
					maior = altura;
				}
				// Verifica menor
				if (altura < menor) {
					menor = altura;
				}

				somaAlturas += altura;
				contador++;
			} else {
				System.out.println("Altura inválida! Digite um valor real entre 0 e 3 metros.");
			}
		}

		// Exibição dos resultados
		if (contador > 0) {
			double media = somaAlturas / contador;
			System.out.println("\n--- Resultado das Alturas ---");
			System.out.printf("Maior altura: %.2f m\n", maior);
			System.out.printf("Menor altura: %.2f m\n", menor);
			System.out.printf("Média de altura: %.2f m\n", media);
		} else {
			System.out.println("\nNenhuma altura válida foi registrada.");
		}

		leitor.close();

	}

}
