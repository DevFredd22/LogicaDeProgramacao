package atvidade;

import java.util.Scanner;

public class Nivel_15 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int meses;
		double[] plano = { 0.0, 50.0, 80.0, 120.0 };
		System.out.println(
				"Qual Plano voce deseja?\n(1)Plano Simples- 50,00 Por mês\n(2)Plano Comum-80,00 Por mês\n(3)Plano Premium-120,00 por mês");
		int indice = sc.nextInt();
		System.out.println("Quantos meses você quer pagar antecipadamente?");
		meses = sc.nextInt();

		if (meses == 0) {

			System.out.println("Erro\nPague entre 1-48 meses antecipadamente");
			meses = sc.nextInt();
		}

		else {

			double total = meses * plano[indice];

			System.out.printf("O valor ficou %.2f", total);
		}
		sc.close();
	}

}
