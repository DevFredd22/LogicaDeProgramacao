package atvidade3;

import java.util.Scanner;

public class Exercicio_06 {
	
	public static void main(String[] args) {
		
		Scanner leitor = new Scanner(System.in);
        int numero;

        // 1. Validação: Repete enquanto o número for menor ou igual a zero
        do {
            System.out.print("Digite um número inteiro positivo: ");
            numero = leitor.nextInt();

            if (numero <= 0) {
                System.out.println("Erro: O número precisa ser positivo (maior que 0)!");
            }
        } while (numero <= 0);

        // 2. Exibição da Tabuada
        System.out.println("\n--- Tabuada do " + numero + " ---");
        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }

        leitor.close();
		
	}

}
