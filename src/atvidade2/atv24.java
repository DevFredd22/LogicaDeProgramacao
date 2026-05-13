package atvidade2;

import java.util.Scanner;

public class atv24 {
	
	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);

	        int numero;
	        int contador = 0;

	        for (int i = 1; i <= 8; i++) {

	            System.out.print("Digite o " + i + "º número: ");
	            numero = sc.nextInt();

	            if (numero > 10) {
	                contador++;
	            }
	        }

	        System.out.println("Quantidade de números maiores que 10: " + contador);

	        sc.close();
	}

}
