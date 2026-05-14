package atvidade3;

import java.util.Scanner;

public class Exercicio_07 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		double saldo = 1000.00;
		int opcao = 0;

		System.out.println("Bem-vindo ao Banco Gemini!");

		while (opcao != 4) {
			// Exibição do Menu
			System.out.println("\n--- MENU ---");
			System.out.println("1 — Depositar");
			System.out.println("2 — Sacar");
			System.out.println("3 — Ver saldo");
			System.out.println("4 — Sair");
			System.out.print("Escolha uma opção: ");

			opcao = leitor.nextInt();

			switch (opcao) {
			case 1:
				System.out.print("Digite o valor do depósito: R$ ");
				double deposito = leitor.nextDouble();
				if (deposito > 0) {
					saldo += deposito;
					System.out.println("Depósito realizado com sucesso!");
				} else {
					System.out.println("Valor de depósito inválido.");
				}
				break;

			case 2:
				System.out.print("Digite o valor do saque: R$ ");
				double saque = leitor.nextDouble();
				if (saque > 0 && saque <= saldo) {
					saldo -= saque;
					System.out.println("Saque realizado com sucesso!");
				} else if (saque > saldo) {
					System.out.println("Erro: Saldo insuficiente.");
				} else {
					System.out.println("Valor de saque inválido.");
				}
				break;

			case 3:
				System.out.printf("Seu saldo atual é: R$ %.2f\n", saldo);
				break;

			case 4:
				System.out.println("Encerrando o sistema. Obrigado por usar nosso banco!");
				break;

			default:
				System.out.println("Opção inválida! Tente novamente.");
				break;
			}
		}

		leitor.close();

	}

}
