package atvidade3;

import java.util.Scanner;

public class Exercicio_01 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		int numero;
		int soma = 0;
		int quantidade = 0;

		System.out.println("Digite números inteiros (digite 0 para sair):");

		while (true) {
			numero = leitor.nextInt();

			// Condição de parada: se o número for 0, sai do laço
			if (numero == 0) {
				break;
			}

			soma += numero; // Acumula a soma
			quantidade++; // Incrementa o contador
		}

		// Verifica se algum número além do zero foi digitado para evitar divisão por
		// zero
		if (quantidade > 0) {
			double media = (double) soma / quantidade;

			System.out.println("\n--- Resultados ---");
			System.out.println("Soma dos números: " + soma);
			System.out.println("Quantidade de números: " + quantidade);
			System.out.println("Média dos números: " + media);
		} else {
			System.out.println("Nenhum número (além do 0) foi digitado.");
		}

		leitor.close();

	}

}
