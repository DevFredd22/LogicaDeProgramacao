package atvidade2;

import java.util.Scanner;

public class atv10 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite um numero inteiro");
		int N = sc.nextInt();

		for (int limite = N; limite >= 1; limite--) {
			System.out.println(limite);
		}
	}

}
