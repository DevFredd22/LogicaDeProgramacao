package atvidade6;

import java.util.Scanner;

public class Questao_8 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		int totalAlunos = 5;
		String[] nomes = new String[totalAlunos];
		double[] notas1 = new double[totalAlunos];
		double[] notas2 = new double[totalAlunos];

		// Passo 1: Entrada de dados
		for (int i = 0; i < totalAlunos; i++) {
			System.out.println("\n--- Aluno " + (i + 1) + " ---");
			System.out.print("Nome: ");
			nomes[i] = leitor.next();

			System.out.print("Nota 1: ");
			notas1[i] = leitor.nextDouble();

			System.out.print("Nota 2: ");
			notas2[i] = leitor.nextDouble();
		}

		// Passo 2: Cabeçalho do Boletim
		System.out.println("\n================ BOLETIM ESCOLAR ================");
		System.out.printf("%-15s | %-6s | %-10s\n", "NOME", "MÉDIA", "SITUAÇÃO");
		System.out.println("-------------------------------------------------");

		// Passo 3: Processamento e Saída
		for (int i = 0; i < totalAlunos; i++) {
			double media = (notas1[i] + notas2[i]) / 2;
			String situacao = (media >= 7.0) ? "APROVADO" : "REPROVADO";

			System.out.printf("%-15s | %-6.1f | %-10s\n", nomes[i], media, situacao);
		}
		System.out.println("=================================================");

		leitor.close();

	}
}
