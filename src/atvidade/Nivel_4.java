package atvidade;

import java.util.Scanner;

public class Nivel_4 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		double salario = 0.0;
		int indice;
		double[] bonus = { 0.0, 20, 10, 5 };
		double aumento;
		double novo_Salario;
		
		System.out.println("Digite Seu Salario");
		salario = sc.nextDouble();

		System.out.println("Digite seu cargo\n(1)Gerente\n(2)Supervisor\n(3)Funcionario:");
		indice = sc.nextInt();

		aumento = bonus[indice] / 100 * salario;
		novo_Salario = salario + aumento;
		
		System.out.println("Devido a mudanças na diretoria, seu salario ganhará um aumento de " + bonus[indice]
				+ "%\nSalario Inicial:" + salario + "\nSalario Com Bonus: " + novo_Salario);

	}

}
