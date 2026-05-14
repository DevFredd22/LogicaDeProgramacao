package atvidade3;

import java.util.Scanner;

public class Exercicio_20 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);
		int opcao = 0;
		double num1, num2, resultado;

		System.out.println("=== Calculadora Gemini ===");

		while (true) {
			// Exibição do Menu
			System.out.println("\nMenu de Operações:");
			System.out.println("1 — Somar");
			System.out.println("2 — Subtrair");
			System.out.println("3 — Multiplicar");
			System.out.println("4 — Dividir");
			System.out.println("5 — Sair");
			System.out.print("Escolha uma opção: ");
			opcao = leitor.nextInt();

			// Condição de saída imediata
			if (opcao == 5) {
				System.out.println("Encerrando a calculadora... Até logo!");
				break;
			}

			// Validação de opção antes de pedir os números
			if (opcao < 1 || opcao > 5) {
				System.out.println("Opção inválida! Tente novamente.");
				continue; // Volta para o início do laço
			}

			// Solicitação dos números
			System.out.print("Digite o primeiro número: ");
			num1 = leitor.nextDouble();
			System.out.print("Digite o segundo número: ");
			num2 = leitor.nextDouble();

			// Execução da operação
			switch (opcao) {
			case 1:
				resultado = num1 + num2;
				System.out.println("Resultado da Soma: " + resultado);
				break;
			case 2:
				resultado = num1 - num2;
				System.out.println("Resultado da Subtração: " + resultado);
				break;
			case 3:
				resultado = num1 * num2;
				System.out.println("Resultado da Multiplicação: " + resultado);
				break;
			case 4:
				// Validação para evitar divisão por zero
				if (num2 != 0) {
					resultado = num1 / num2;
					System.out.println("Resultado da Divisão: " + resultado);
				} else {
					System.out.println("Erro: Não é possível dividir por zero!");
				}
				break;
			}
		}

		leitor.close();

	}

}
