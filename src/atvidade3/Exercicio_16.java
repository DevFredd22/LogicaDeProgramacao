package atvidade3;

import java.util.Scanner;

public class Exercicio_16 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		int somaMultiplos = 0;
		int quantidadeMultiplos = 0;
		int numero;

		System.out.println("Digite números inteiros (0 para sair):");

		while (true) {
			numero = leitor.nextInt();

			// Condição de parada
			if (numero == 0) {
				break;
			}

			// Um número é múltiplo de 5 se o resto da divisão por 5 for 0
			if (numero % 5 == 0) {
				somaMultiplos += numero; // Acumula o valor
				quantidadeMultiplos++; // Conta mais um
			}
		}

		System.out.println("\n--- Resultado Final ---");
		if (quantidadeMultiplos > 0) {
			System.out.println("Soma dos múltiplos de 5: " + somaMultiplos);
			System.out.println("Quantidade de múltiplos de 5: " + quantidadeMultiplos);
		} else {
			System.out.println("Nenhum múltiplo de 5 foi digitado.");
		}

		leitor.close();

	}
}
