package atvidade;

import java.util.Scanner;

public class Nivel_6 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int numero = sc.nextInt();
		
		if(numero%2!=0) {
			
			System.out.println("Numero Impar");
			
			
		}
		
		else {
			
			System.out.println("Numero par");
		}
	}

}
