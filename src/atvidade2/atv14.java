package atvidade2;

import java.util.Scanner;

public class atv14 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int numero;

		System.out.print("Digite um número: ");
		numero = sc.nextInt();

		System.out.println("\nNúmeros ímpares até " + numero + ":");

		for (int i = 0; i <= numero; i++) {

			if (i % 2 != 0) {
				System.out.println(i);
			}

		}

		sc.close();

	}

}
