package atvidade6;

import java.util.Scanner;

public class Questao_7 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		// Criando os vetores para armazenar 5 funcionários
		String[] nomes = new String[5];
		double[] salarios = new double[5];

		// Passo 1: Entrada de dados
		System.out.println("--- Cadastro de Funcionários ---");
		for (int i = 0; i < 5; i++) {
			System.out.print("Nome do funcionário " + (i + 1) + ": ");
			nomes[i] = leitor.next();

			System.out.print("Salário: R$ ");
			salarios[i] = leitor.nextDouble();
		}

		// Passo 2: Filtro e Exibição
		System.out.println("\n--- FUNCIONÁRIOS COM SALÁRIO ACIMA DE R$ 3.000,00 ---");
		boolean encontrou = false;

		for (int i = 0; i < 5; i++) {
			if (salarios[i] > 3000.00) {
				System.out.printf("Nome: %-15s | Salário: R$ %.2f\n", nomes[i], salarios[i]);
				encontrou = true;
			}
		}

		// Caso ninguém receba acima do valor estipulado
		if (!encontrou) {
			System.out.println("Nenhum funcionário cadastrado recebe acima de R$ 3.000,00.");
		}

		leitor.close();
	}
}
