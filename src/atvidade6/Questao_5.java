package atvidade6;

import java.util.Scanner;

public class Questao_5 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		// --- FASE 1: CADASTRO ---
		System.out.println("=== CADASTRO DO SISTEMA ===");
		System.out.print("Defina seu usuário: ");
		String usuarioCadastrado = leitor.next();

		System.out.print("Defina sua senha: ");
		String senhaCadastrada = leitor.next();

		System.out.println("\nCadastro realizado com sucesso!\n");

		// --- FASE 2: LOGIN ---
		System.out.println("=== TELA DE LOGIN ===");
		System.out.print("Usuário: ");
		String usuarioLogin = leitor.next();

		System.out.print("Senha: ");
		String senhaLogin = leitor.next();

		// --- FASE 3: VALIDAÇÃO ---
		// Usamos .equals() para comparar o conteúdo das Strings
		if (usuarioLogin.equals(usuarioCadastrado) && senhaLogin.equals(senhaCadastrada)) {
			System.out.println("\nAcesso permitido! Bem-vindo ao sistema.");
		} else {
			System.out.println("\nUsuário ou senha inválidos.");
		}

		leitor.close();

	}

}
