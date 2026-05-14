package atvidade6;

import java.util.Scanner;

public class Questao_9 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);
		double[] temperaturas = new double[7];
		double soma = 0;

		// Passo 1: Entrada de dados
		System.out.println("--- Registro de Temperaturas da Semana ---");
		for (int i = 0; i < 7; i++) {
			System.out.print("Temperatura do dia " + (i + 1) + ": ");
			temperaturas[i] = leitor.nextDouble();
			soma += temperaturas[i]; // Já vamos somando para a média
		}

		// Passo 2: Localizar Maior e Menor
		double maior = temperaturas[0];
		double menor = temperaturas[0];

		for (int i = 1; i < 7; i++) {
			if (temperaturas[i] > maior) {
				maior = temperaturas[i];
			}
			if (temperaturas[i] < menor) {
				menor = temperaturas[i];
			}
		}

		// Passo 3: Cálculo da média e exibição
		double media = soma / 7;

		System.out.println("\n--- RELATÓRIO SEMANAL ---");
		System.out.printf("Maior Temperatura: %.1f°C\n", maior);
		System.out.printf("Menor Temperatura: %.1f°C\n", menor);
		System.out.printf("Temperatura Média: %.1f°C\n", media);

		leitor.close();
	}

}
