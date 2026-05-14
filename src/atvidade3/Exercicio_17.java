package atvidade3;

import java.util.Scanner;

public class Exercicio_17 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		String usuarioCorreto = "admin";
		String senhaCorreta = "1234";

		String usuarioDigitado;
		String senhaDigitada;
		boolean acessoConcedido = false;

		System.out.println("--- Sistema de Autenticação ---");

		while (!acessoConcedido) {
			System.out.print("Usuário: ");
			usuarioDigitado = leitor.next();

			System.out.print("Senha: ");
			senhaDigitada = leitor.next();

			// Verifica se os dois campos correspondem aos valores esperados
			if (usuarioDigitado.equals(usuarioCorreto) && senhaDigitada.equals(senhaCorreta)) {
				System.out.println("\nLogin realizado com sucesso! Bem-vindo.");
				acessoConcedido = true; // Quebra o laço while
			} else {
				System.out.println("\nUsuário ou senha incorretos. Tente novamente.\n");
			}
		}

		leitor.close();
	}
}
