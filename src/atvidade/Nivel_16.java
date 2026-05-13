package atvidade;

import java.util.Scanner;

public class Nivel_16 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		double altura;
		double peso;
		double imc;

		System.out.println("Digite a altura");
		altura = sc.nextDouble();

		System.out.println("Digite o peso");
		peso = sc.nextDouble();

		System.out.println("O Que voce deseja saber?\n(1)Classificação\n(2)IMC");
		int escolha = sc.nextInt();

		imc = peso / (altura * altura);

		if (escolha == 1) {
			if (imc < 18.5) {
				System.out.println("Classificação: Abaixo do peso");
			} else if (imc < 25) {
				System.out.println("Classificação: Peso normal");
			} else if (imc < 30) {
				System.out.println("Classificação: Sobrepeso");
			} else {
				System.out.println("Classificação: Obesidade");
			}

		}

		else {
			System.out.printf("IMC: %.2f\n", imc);
		}

		sc.close();
	}

}
