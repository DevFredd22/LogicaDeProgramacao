package atvidade4;

import java.util.Scanner;

public class Exercicio_03 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int []vetor = new int[5];
	
		System.out.print("Digite 5 valores Inteiros no vetor:\nIndice 00-> ");
		vetor [0] = sc.nextInt();
		
		System.out.print("\nIndice 01 ->");
		vetor[1] = sc.nextInt();
		
		System.out.print("\nIndice 02 ->");
		vetor[2] = sc.nextInt();
		
		System.out.print("\nIndice 03 ->");
		vetor[3] = sc.nextInt();
		
		System.out.print("\nIndice 04 ->");
		vetor[4] = sc.nextInt();
		
		
		System.out.println("Indice 00:"+ vetor[0]);
		
	
	}
	
}
