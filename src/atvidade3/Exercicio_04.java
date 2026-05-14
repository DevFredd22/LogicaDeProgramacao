package atvidade3;

import java.util.Scanner;

public class Exercicio_04 {
	
	public static void main(String[] args) {
		
		Scanner leitor = new Scanner(System.in);

        int somaPares = 0;
        int somaImpares = 0;
        int numero;

        System.out.println("Digite números inteiros (0 para sair):");

        while (true) {
            numero = leitor.nextInt();

            if (numero == 0) {
                break;
            }

            // Verifica se o número é par ou ímpar usando o resto da divisão (%)
            if (numero % 2 == 0) {
                somaPares += numero; // Adiciona o valor do número à soma dos pares
            } else {
                somaImpares += numero; // Adiciona o valor do número à soma dos ímpares
            }
        }

        System.out.println("\n--- Resultado das Somas ---");
        System.out.println("Soma total dos números PARES: " + somaPares);
        System.out.println("Soma total dos números ÍMPARES: " + somaImpares);

        leitor.close();
		
	}

}
