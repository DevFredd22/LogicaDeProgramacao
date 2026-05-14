package atvidade4;

import java.util.Scanner;

public class Exercicio_07 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int[] vetor = new int[5];

		System.out.print("Indice 00--->");
		vetor[0] = sc.nextInt();

		System.out.print("Indice 01--->");
		vetor[1] = sc.nextInt();

		System.out.print("Indice 02--->");
		vetor[2] = sc.nextInt();

		System.out.print("Indice 03--->");
		vetor[3] = sc.nextInt();

		System.out.print("Indice 04--->");
		vetor[4] = sc.nextInt();

		for (int limite = 0; limite < 5; limite++) {

			if (vetor[limite] > 10) {

				System.out.println(vetor[limite]);
			}

		}

		sc.close();

	}

}
