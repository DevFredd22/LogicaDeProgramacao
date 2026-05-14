package atvidade3;

import java.util.Scanner;

public class Exercicio_11 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		// Inicialização dos contadores
		int faixa1 = 0; // 0 a 25
		int faixa2 = 0; // 26 a 50
		int faixa3 = 0; // 51 a 75
		int faixa4 = 0; // 76 a 100
		int numero;

		System.out.println("Digite números inteiros (digite um número negativo para sair):");

		while (true) {
			numero = leitor.nextInt();

			// Condição de parada: qualquer número negativo (ex: -1)
			if (numero < 0) {
				break;
			}

			// Verificação das faixas
			if (numero >= 0 && numero <= 25) {
				faixa1++;
			} else if (numero >= 26 && numero <= 50) {
				faixa2++;
			} else if (numero >= 51 && numero <= 75) {
				faixa3++;
			} else if (numero >= 76 && numero <= 100) {
				faixa4++;
			} else {
				System.out.println("O número " + numero + " está fora das faixas (0-100).");
			}
		}

		// Exibição dos resultados
		System.out.println("\n--- Resultado da Contagem ---");
		System.out.println("[0 - 25]:   " + faixa1);
		System.out.println("[26 - 50]:  " + faixa2);
		System.out.println("[51 - 75]:  " + faixa3);
		System.out.println("[76 - 100]: " + faixa4);

		leitor.close();

	}

}
