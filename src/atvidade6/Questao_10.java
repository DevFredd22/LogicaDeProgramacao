package atvidade6;

import java.util.Scanner;

public class Questao_10 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		int votosJava = 0;
		int votosPython = 0;
		int votosJS = 0;
		int voto;

		System.out.println("=== VOTAÇÃO: LINGUAGEM FAVORITA ===");
		System.out.println("1 - Java | 2 - Python | 3 - JavaScript");

		// Passo 1: Coleta de votos
		for (int i = 1; i <= 10; i++) {
			System.out.print("Voto da pessoa " + i + ": ");
			voto = leitor.nextInt();

			// Passo 2: Contabilização (Switch é perfeito aqui)
			switch (voto) {
			case 1:
				votosJava++;
				break;
			case 2:
				votosPython++;
				break;
			case 3:
				votosJS++;
				break;
			default:
				System.out.println("Voto inválido! (Não será contabilizado)");
				i--; // Decrementa para que a pessoa vote novamente
				break;
			}
		}

		// Passo 3: Exibição dos resultados
		System.out.println("\n--- RESULTADO DA VOTAÇÃO ---");
		System.out.println("Java: " + votosJava + " votos");
		System.out.println("Python: " + votosPython + " votos");
		System.out.println("JavaScript: " + votosJS + " votos");

		// Passo 4: Verificar o vencedor
		System.out.print("\nLinguagem mais votada: ");
		if (votosJava >= votosPython && votosJava >= votosJS) {
			System.out.println("Java");
		} else if (votosPython >= votosJava && votosPython >= votosJS) {
			System.out.println("Python");
		} else {
			System.out.println("JavaScript");
		}

		leitor.close();

	}

}
