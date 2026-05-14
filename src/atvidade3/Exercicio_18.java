package atvidade3;

import java.util.Scanner;

public class Exercicio_18 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		double totalCompra = 0;
		int quantidadeProdutos = 0;
		double preco;

		System.out.println("--- Sistema de Vendas ---");
		System.out.println("Digite os preços dos produtos (digite 0 para finalizar):");

		while (true) {
			System.out.print("Preço do produto: R$ ");
			preco = leitor.nextDouble();

			// Condição de parada
			if (preco == 0) {
				break;
			}

			// Validação simples: ignora preços negativos
			if (preco > 0) {
				totalCompra += preco; // Acumula o valor total
				quantidadeProdutos++; // Conta o item
			} else {
				System.out.println("Preço inválido! Digite um valor positivo.");
			}
		}

		// Exibição dos resultados
		if (quantidadeProdutos > 0) {
			double mediaPreco = totalCompra / quantidadeProdutos;

			System.out.println("\n--- Resumo da Compra ---");
			System.out.printf("Total da compra:     R$ %.2f\n", totalCompra);
			System.out.println("Quantidade de itens: " + quantidadeProdutos);
			System.out.printf("Média de preço:      R$ %.2f\n", mediaPreco);
		} else {
			System.out.println("\nNenhum produto foi registrado.");
		}

		leitor.close();

	}
}
