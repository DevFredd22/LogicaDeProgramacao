package atvidade3;

import java.util.Scanner;

public class Exercicio_12 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		int homens = 0;
		int mulheres = 0;
		String entrada = "";

		System.out.println("Controle de Censo");
		System.out.println("Digite M para Masculino, F para Feminino ou S para Sair:");

		while (true) {
			System.out.print("Sexo: ");
			entrada = leitor.next().toUpperCase(); // Lê e converte para maiúsculo

			if (entrada.equals("S")) {
				break;
			}

			if (entrada.equals("M")) {
				homens++;
			} else if (entrada.equals("F")) {
				mulheres++;
			} else {
				System.out.println("Opção inválida! Digite M, F ou S.");
			}
		}

		System.out.println("\n--- Resultado Final ---");
		System.out.println("Total de Homens: " + homens);
		System.out.println("Total de Mulheres: " + mulheres);

		leitor.close();
	}

}
