package atvidade6;

import java.util.Scanner;

public class Questao_1 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		// Declaração dos vetores com 5 posições cada
		String[] nomes = new String[5];
		double[] notas = new double[5];

		// Passo 1: Leitura dos dados
		System.out.println("--- Cadastro de Notas ---");
		for (int i = 0; i < 5; i++) {
			System.out.print("Nome do " + (i + 1) + "º aluno: ");
			nomes[i] = leitor.next();

			System.out.print("Nota do " + (i + 1) + "º aluno: ");
			notas[i] = leitor.nextDouble();
			System.out.println("-------------------------");
		}

		// Passo 2 e 3: Processamento e Exibição
		System.out.println("\n--- RESULTADO FINAL ---");
		System.out.printf("%-15s | %-6s | %-10s\n", "ALUNO", "NOTA", "SITUAÇÃO");
		System.out.println("------------------------------------------");

		for (int i = 0; i < 5; i++) {
			String situacao = (notas[i] >= 7) ? "Aprovado" : "Reprovado";

			// Exibe os dados formatados em colunas
			System.out.printf("%-15s | %-6.1f | %-10s\n", nomes[i], notas[i], situacao);
		}

		leitor.close();

	}

}
