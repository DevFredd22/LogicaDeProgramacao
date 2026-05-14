package atvidade5;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PARTE2_DESAFIO_02 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Tem Quantos Alunos?");
		int indice = sc.nextInt();

		String[] aluno = new String[indice];
		Double[] nota = new Double[indice];
		String aprovados = " \n";
		String reprovados = "";
		List<String> alunosAp = new ArrayList<>();
		List<String> alunosRp = new ArrayList<>();

		for (int limite = 0; limite < indice; limite++) {

			System.out.print(1 + limite + ")Digite o nome do Aluno: ");
			aluno[limite] = sc.next();

			System.out.print("\nDigite a Nota: ");
			nota[limite] = sc.nextDouble();

		}

		System.out.println("Alunos Aprovados  |  Notas");

		for (int limite = 0; limite < indice; limite++) {
			if (nota[limite] >= 7) {
				System.out.println(aluno[limite] + "               " + nota[limite] + "\n");
			}

		}

		System.out.println("Alunos Reprovados  |  Notas");

		for (int limite = 0; limite < indice; limite++) {
			if (nota[limite] < 7) {
				System.out.println(aluno[limite] + "               " + nota[limite] + "\n\n");
			}

		}
		sc.close();
	}

}
