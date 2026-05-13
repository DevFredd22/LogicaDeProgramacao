package atvidade2;

import java.util.Scanner;

public class atv17 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int n;
		int soma = 0;

		System.out.print("Digite um número: ");
		n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			soma += i;
		}

		System.out.println("Soma de 1 até " + n + ": " + soma);

		sc.close();
	}
}
