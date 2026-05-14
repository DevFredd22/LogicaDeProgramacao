package atvidade6;

import java.util.Scanner;

public class Questao_4 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		String[] nomes = new String[5];
		double[] frequencias = new double[5];

		// Passo 1: Entrada de dados
		System.out.println("--- Registro de Frequência ---");
		for (int i = 0; i < 5; i++) {
			System.out.print("Nome do aluno " + (i + 1) + ": ");
			nomes[i] = leitor.next();

			System.out.print("Frequência (em %): ");
			frequencias[i] = leitor.nextDouble();
		}

		// Passo 2: Verificação e Saída
		System.out.println("\n--- ALUNOS REPROVADOS POR FALTA (Abaixo de 75%) ---");
		boolean houveReprovados = false;

		for (int i = 0; i < 5; i++) {
			// Condição para reprovação
			if (frequencias[i] < 75.0) {
				System.out.printf("Aluno: %-15s | Frequência: %.1f%%\n", nomes[i], frequencias[i]);
				houveReprovados = true;
			}
		}

		if (!houveReprovados) {
			System.out.println("Nenhum aluno foi reprovado por falta.");
		}

		leitor.close();

	}

}
