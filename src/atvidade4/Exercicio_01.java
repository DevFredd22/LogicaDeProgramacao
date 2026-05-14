package atvidade4;

import java.util.Scanner;

public class Exercicio_01 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int []vetor= new int[5];
		
		System.out.print("Digite os valores referentes aos 5 indices do vetor\n(1)Indice->");
		vetor[0] = sc.nextInt();
		
		System.out.print("\n(2)Indice->");
		vetor[1] = sc.nextInt();
		
		System.out.print("\n(3)Indice->");
		vetor[2] = sc.nextInt();
		
		System.out.print("\n(4)Indice->");
		vetor[3] = sc.nextInt();
		
		System.out.print("\n(5)Indice->");
		vetor[4] = sc.nextInt();
		
		for(int geral: vetor) {
			System.out.println(geral);
		}
		
		sc.close();
	}
}
