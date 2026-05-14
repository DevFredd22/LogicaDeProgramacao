package atvidade6;

import java.util.Scanner;

public class Questao_2 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		String[] nomes = new String[5];
		double[] precos = new double[5];

		// Passo 1: Leitura
		for (int i = 0; i < 5; i++) {
			System.out.print("Nome do " + (i + 1) + "º produto: ");
			nomes[i] = leitor.next();
			System.out.print("Preço do " + (i + 1) + "º produto: ");
			precos[i] = leitor.nextDouble();
		}

		// Variáveis para encontrar os extremos
		int indiceCaro = 0;
		int indiceBarato = 0;

		// Passo 2: Processamento (Localizar maior e menor)
		for (int i = 1; i < 5; i++) {
			if (precos[i] > precos[indiceCaro]) {
				indiceCaro = i;
			}
			if (precos[i] < precos[indiceBarato]) {
				indiceBarato = i;
			}
		}

		// Passo 3: Exibição
		System.out.println("\n--- PRODUTOS CADASTRADOS ---");
		for (int i = 0; i < 5; i++) {
			System.out.printf("%s - R$ %.2f\n", nomes[i], precos[i]);
		}

		System.out.println("\n--- ANÁLISE DE PREÇOS ---");
		System.out.printf("Mais caro: %s (R$ %.2f)\n", nomes[indiceCaro], precos[indiceCaro]);
		System.out.printf("Mais barato: %s (R$ %.2f)\n", nomes[indiceBarato], precos[indiceBarato]);

		leitor.close();

	}
}
