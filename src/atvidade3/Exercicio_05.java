package atvidade3;

import java.util.Scanner;

public class Exercicio_05 {
	
	public static void main(String[] args) {
		
		Scanner leitor = new Scanner(System.in);

        int maiores = 0;
        int menores = 0;
        int somaIdades = 0;
        int totalPessoas = 0;
        int idade;

        System.out.println("Digite as idades (digite 0 para encerrar):");

        while (true) {
            idade = leitor.nextInt();

            // Condição de parada
            if (idade <= 0) {
                break;
            }

            // Verifica se é maior ou menor de idade
            if (idade >= 18) {
                maiores++;
            } else {
                menores++;
            }

            // Acumula dados para a média
            somaIdades += idade;
            totalPessoas++;
        }

        // Exibe os resultados se pelo menos uma idade foi inserida
        if (totalPessoas > 0) {
            double media = (double) somaIdades / totalPessoas;

            System.out.println("\n--- Relatório de Idades ---");
            System.out.println("Maiores de idade: " + maiores);
            System.out.println("Menores de idade: " + menores);
            System.out.printf("Média das idades: %.2f\n", media);
        } else {
            System.out.println("Nenhuma idade válida foi registrada.");
        }

        leitor.close();
	}

}
