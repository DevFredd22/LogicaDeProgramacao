package atvidade3;

import java.util.Scanner;

public class Exercicio_14 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		int votosA = 0, votosB = 0, votosC = 0;
		int opcao = -1;

		System.out.println("--- Sistema de Votação Eletrônica ---");

		while (opcao != 0) {
			System.out.println("\nOpções:");
			System.out.println("1 — Candidato A");
			System.out.println("2 — Candidato B");
			System.out.println("3 — Candidato C");
			System.out.println("0 — Encerrar votação");
			System.out.print("Digite seu voto: ");

			opcao = leitor.nextInt();

			switch (opcao) {
			case 1:
				votosA++;
				break;
			case 2:
				votosB++;
				break;
			case 3:
				votosC++;
				break;
			case 0:
				System.out.println("Encerrando e processando votos...");
				break;
			default:
				System.out.println("Opção inválida! Voto não computado.");
				break;
			}
		}

		// Exibição dos totais
		System.out.println("\n--- Resultado Final ---");
		System.out.println("Candidato A: " + votosA + " votos");
		System.out.println("Candidato B: " + votosB + " votos");
		System.out.println("Candidato C: " + votosC + " votos");

		// Lógica para determinar o vencedor
		System.out.print("Vencedor: ");
		if (votosA > votosB && votosA > votosC) {
			System.out.println("Candidato A");
		} else if (votosB > votosA && votosB > votosC) {
			System.out.println("Candidato B");
		} else if (votosC > votosA && votosC > votosB) {
			System.out.println("Candidato C");
		} else if (votosA == 0 && votosB == 0 && votosC == 0) {
			System.out.println("Nenhum voto computado.");
		} else {
			System.out.println("Empate entre candidatos!");
		}

		leitor.close();

	}

}
