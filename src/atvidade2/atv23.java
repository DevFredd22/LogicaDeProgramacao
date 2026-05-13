package atvidade2;

import java.util.Scanner;

public class atv23 {
	
	public static void main(String[] args) {
	
		  Scanner sc = new Scanner(System.in);

	        int numero;
	        int positivos = 0;

	        for (int i = 1; i <= 10; i++) {

	            System.out.print("Digite o " + i + "º número: ");
	            numero = sc.nextInt();

	            if (numero > 0) {
	                positivos++;
	            }
	        }

	        System.out.println("Quantidade de números positivos: " + positivos);

	        sc.close();
		
	}

}
