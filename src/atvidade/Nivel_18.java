package atvidade;

import java.util.Scanner;

public class Nivel_18 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int voto;

		System.out.println("=== SISTEMA DE VOTAÇÃO ===");
		System.out.println("1 - Candidato A");
		System.out.println("2 - Candidato B");
		System.out.println("3 - Candidato C");

		System.out.print("Digite seu voto: ");
		voto = sc.nextInt();

		switch (voto) {

		case 1:
			System.out.println("Voto confirmado para o Candidato A.");
			break;

		case 2:
			System.out.println("Voto confirmado para o Candidato B.");
			break;

		case 3:
			System.out.println("Voto confirmado para o Candidato C.");
			break;

		default:
			System.out.println("Voto inválido.");
		}

		sc.close();
	}

}
