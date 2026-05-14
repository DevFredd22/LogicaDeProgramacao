package atvidade6;

import java.util.Scanner;

public class Questao_6 {
	
	public static void main(String[] args) {
		
		Scanner leitor = new Scanner(System.in);

        String[] pecas = new String[5];
        double[] precos = new double[5];

        // Passo 1: Entrada de dados
        System.out.println("--- Cadastro de Estoque ---");
        for (int i = 0; i < 5; i++) {
            System.out.print("Nome da " + (i + 1) + "ª peça: ");
            pecas[i] = leitor.next();
            System.out.print("Preço: R$ ");
            precos[i] = leitor.nextDouble();
        }

        // Passo 2: Relatório de peças ACIMA de R$ 100
        System.out.println("\n--- PEÇAS ACIMA DE R$ 100,00 ---");
        boolean encontrouCaro = false;
        for (int i = 0; i < 5; i++) {
            if (precos[i] > 100) {
                System.out.printf("%-15s | R$ %.2f\n", pecas[i], precos[i]);
                encontrouCaro = true;
            }
        }
        if (!encontrouCaro) System.out.println("Nenhuma peça encontrada nesta faixa.");

        // Passo 3: Relatório de peças ABAIXO de R$ 100
        System.out.println("\n--- PEÇAS ATÉ R$ 100,00 ---");
        boolean encontrouBarato = false;
        for (int i = 0; i < 5; i++) {
            if (precos[i] <= 100) {
                System.out.printf("%-15s | R$ %.2f\n", pecas[i], precos[i]);
                encontrouBarato = true;
            }
        }
        if (!encontrouBarato) System.out.println("Nenhuma peça encontrada nesta faixa.");

        leitor.close();
    }
	}


