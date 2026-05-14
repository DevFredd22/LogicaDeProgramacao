package atvidade3;

import java.util.Scanner;

public class Exercicio_10 {
	
	public static void main(String[] args) {
		
		Scanner leitor = new Scanner(System.in);

        double somaNotas = 0;
        int quantidadeValidas = 0;
        double nota;

        System.out.println("Digite as notas (entre 0 e 10).");
        System.out.println("Para encerrar e ver a média, digite -1.");

        while (true) {
            System.out.print("Digite uma nota: ");
            nota = leitor.nextDouble();

            // Condição de parada
            if (nota == -1) {
                break;
            }

            // Validação da nota (deve estar entre 0 e 10)
            if (nota >= 0 && nota <= 10) {
                somaNotas += nota;
                quantidadeValidas++;
            } else {
                System.out.println("Nota inválida! A nota deve estar entre 0 e 10.");
            }
        }

        // Cálculo e exibição do resultado
        if (quantidadeValidas > 0) {
            double media = somaNotas / quantidadeValidas;
            System.out.printf("\nQuantidade de notas válidas: %d", quantidadeValidas);
            System.out.printf("\nMédia das notas: %.2f\n", media);
        } else {
            System.out.println("\nNenhuma nota válida foi digitada.");
        }

        leitor.close();
	}

}
