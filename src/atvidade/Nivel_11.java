package atvidade;

import java.util.Scanner;

public class Nivel_11 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		double Salario = 0.0;
		double[] Imposto = { 0, 8, 12, 10 };
		int indice = 0;

		double SalarioLiquido;

		System.out.println("Digite o valor do seu salario");
		Salario = sc.nextDouble();

		System.out.println("Voce Mora em qual Estado:\n(1)Bahia\n(2)São Paulo\n(3)Rio de Janeiro");
		indice = sc.nextInt();

		if (indice == 1) {

			SalarioLiquido = Salario - (Salario * Imposto[indice] / 100);
			System.out.println("Salario Bruto é de:" + Salario + "\nImposto cobrado:" + Imposto[indice]
					+ "%\nSalario Liquido:" + SalarioLiquido);

		}

		else if (indice == 2) {

			SalarioLiquido = Salario - (Salario * Imposto[indice] / 100);
			System.out.println("Salario Bruto é de:" + Salario + "\nImposto cobrado:" + Imposto[indice]
					+ "%\nSalario Liquido:" + SalarioLiquido);

		}

		else if (indice == 3) {

			SalarioLiquido = Salario - (Salario * Imposto[indice] / 100);
			System.out.println("Salario Bruto é de:" + Salario + "\nImposto cobrado:" + Imposto[indice]
					+ "%\nSalario Liquido:" + SalarioLiquido);

		}

		else {

			System.out.println("Erro");
		}
	}

}
