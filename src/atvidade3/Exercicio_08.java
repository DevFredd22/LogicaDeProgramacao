package atvidade3;

import java.util.Scanner;

public class Exercicio_08 {
	
	public static void main(String[] args) {
		
Scanner leitor = new Scanner(System.in);
        
        int contadorMultiplos = 0;
        int numero;

        System.out.println("Digite números inteiros (digite 0 para encerrar):");

        while (true) {
            numero = leitor.nextInt();

            // Condição de parada (0 não será contado como múltiplo neste caso)
            if (numero == 0) {
                break;
            }

            // Verifica se o número é múltiplo de 3
            if (numero % 3 == 0) {
                contadorMultiplos++;
            }
        }

        System.out.println("\nQuantidade de números múltiplos de 3: " + contadorMultiplos);

        leitor.close();
	}

}
