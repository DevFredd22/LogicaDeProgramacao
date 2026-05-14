package atvidade6;

import java.util.Scanner;

public class Questao_3 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		String[] produtos = new String[5];
		int[] quantidades = new int[5];

		// Passo 1: Leitura dos dados
		System.out.println("--- Cadastro de Inventário ---");
		for (int i = 0; i < 5; i++) {
			System.out.print("Nome do produto " + (i + 1) + ": ");
			produtos[i] = leitor.next();

			System.out.print("Quantidade em estoque: ");
			quantidades[i] = leitor.nextInt();
		}

		// Passo 2: Verificação e Exibição
		System.out.println("\n--- ALERTA DE ESTOQUE BAIXO (Menos de 10 unidades) ---");
		boolean algumBaixo = false;

		for (int i = 0; i < 5; i++) {
			if (quantidades[i] < 10) {
				System.out.printf("Produto: %-15s | Quantidade: %d\n", produtos[i], quantidades[i]);
				algumBaixo = true;
			}
		}

		// Caso nenhum produto esteja com estoque baixo
		if (!algumBaixo) {
			System.out.println("Todos os produtos estão com níveis de estoque adequados.");
		}

		leitor.close();

	}
}
