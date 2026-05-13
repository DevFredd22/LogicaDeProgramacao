package atvidade;

import java.util.Scanner;

public class Nivel_14 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Digite sua Idade: ");
		int idade = sc.nextInt();

		System.out.println("Voce é Estudante?\n(1)Sim\n(2)Não");
		int est = sc.nextInt();

		if (est == 1) {

			if (idade < 65) {

				System.out.println("Voce paga meia por ser estudante");
			}

			else {

				System.out.println("Voce não paga por ser um idoso");
			}

		}

		else {

			if (idade > 64) {

				System.out.println("Voce não paga por ser idoso");
			} else {

				System.out.println("Voce paga intera por nao ser idoso nem estudante");
			}

		}

		sc.close();
	}

}
