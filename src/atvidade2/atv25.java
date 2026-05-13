package atvidade2;

import java.util.Scanner;

public class atv25 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int numero;
		int pares = 0;
		int impares = 0;

		for (int i = 1; i <= 10; i++) {

			System.out.print("Digite o " + i + "º número: ");
			numero = sc.nextInt();

			if (numero % 2 == 0) {
				pares++;
			} else {
				impares++;
			}
		}

		System.out.println("Quantidade de números pares: " + pares);
		System.out.println("Quantidade de números ímpares: " + impares);

		sc.close();
	}

}
