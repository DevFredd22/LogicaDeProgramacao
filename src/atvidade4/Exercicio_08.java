package atvidade4;

import java.util.Scanner;

public class Exercicio_08 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int[] vetor = new int[5];

		System.out.println("Digite valores entre 1-50");

		System.out.print("Indice 00--->");
		vetor[0] = sc.nextInt();

		while (vetor[0] > 50 || vetor[0] < 1) {

			System.out.println("Digite outro valor");
			System.out.print("Indice 00--->");
			vetor[0] = sc.nextInt();

		}
		System.out.print("Indice 01--->");
		vetor[1] = sc.nextInt();

		while (vetor[1] > 50 || vetor[1] < 1) {

			System.out.println("Digite outro valor");
			System.out.print("Indice 01--->");
			vetor[0] = sc.nextInt();

		}

		System.out.print("Indice 02--->");
		vetor[2] = sc.nextInt();

		while (vetor[2] > 50 || vetor[2] < 1) {

			System.out.println("Digite outro valor");
			System.out.print("Indice 02--->");
			vetor[0] = sc.nextInt();

		}

		System.out.print("Indice 03--->");
		vetor[3] = sc.nextInt();
		while (vetor[3] > 50 || vetor[3] < 1) {

			System.out.println("Digite outro valor");
			System.out.print("Indice 03--->");
			vetor[0] = sc.nextInt();

		}
		System.out.print("Indice 04--->");
		vetor[4] = sc.nextInt();
		while (vetor[4] > 50 || vetor[4] < 1) {

			System.out.println("Digite outro valor");
			System.out.print("Indice 04--->");
			vetor[0] = sc.nextInt();

		}
	}

}
