package atvidade;

import java.util.Scanner;

public class Nivel_19 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		double consumo, valorConta = 0;
		char tipo;

		System.out.print("Digite o consumo em kWh: ");
		consumo = sc.nextDouble();

		System.out.println("\nTipos de residência:");
		System.out.println("R - Residencial");
		System.out.println("C - Comercial");
		System.out.println("I - Industrial");

		System.out.print("Digite o tipo: ");
		tipo = sc.next().toUpperCase().charAt(0);

		switch (tipo) {

		case 'R':
			valorConta = consumo * 0.60;
			break;

		case 'C':
			valorConta = consumo * 0.80;
			break;

		case 'I':
			valorConta = consumo * 1.20;
			break;

		default:
			System.out.println("Tipo inválido.");
			sc.close();
			return;
		}

		System.out.printf("Valor da conta: R$ %.2f\n", valorConta);

		sc.close();
	}

}
