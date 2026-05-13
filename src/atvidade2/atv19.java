package atvidade2;

import java.util.Scanner;

public class atv19 {
	
	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);

	        double numero;
	        double soma = 0;
	        double media;

	        for (int i = 1; i <= 10; i++) {

	            System.out.print("Digite o " + i + "º número: ");
	            numero = sc.nextDouble();

	            soma += numero;
	        }

	        media = soma / 10;

	        System.out.printf("Média dos números: %.2f\n", media);

	        sc.close();
	    }
	}


