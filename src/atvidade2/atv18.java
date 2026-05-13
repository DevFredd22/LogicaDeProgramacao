package atvidade2;

import java.util.Scanner;

public class atv18 {
	
	public static void main(String[] args) {
		
		   Scanner sc = new Scanner(System.in);

	        int numero;
	        int soma = 0;

	        for (int i = 1; i <= 5; i++) {

	            System.out.print("Digite o " + i + "º número: ");
	            numero = sc.nextInt();

	            soma += numero;
	        }

	        System.out.println("Soma dos números: " + soma);
	}

}
