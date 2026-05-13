package atvidade;

import java.util.Scanner;

public class Nivel_17 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		double metros, resultado;
		int opcao;

		System.out.print("Digite o valor em metros: ");
		metros = sc.nextDouble();

		System.out.println("\n1 - Metros para centímetros");
		System.out.println("2 - Metros para milímetros");
		System.out.println("3 - Metros para quilômetros");
		System.out.print("Escolha uma opção: ");
		opcao = sc.nextInt();

		switch (opcao) {

		case 1:
			resultado = metros * 100;
			System.out.println("Resultado: " + resultado + " cm");
			break;

		case 2:
			resultado = metros * 1000;
			System.out.println("Resultado: " + resultado + " mm");
			break;

		case 3:
			resultado = metros / 1000;
			System.out.println("Resultado: " + resultado + " km");
			break;

		default:
			System.out.println("Opção inválida.");
		}

		sc.close();
	}

}
