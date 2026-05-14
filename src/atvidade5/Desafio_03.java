package atvidade5;

import java.util.Scanner;

public class Desafio_03 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Digite o Usuario");
		String user = sc.next();

		System.out.println("Digite a senha");
		int senha = sc.nextInt();

		System.out.println("Usuario: " + user + "\nSenha: " + senha);

		if (user.contains("admin") && senha == 1234) {

			System.out.println("Bem vindo!");

		} else {

			System.out.println("Dados Invalidos!");
		}

		sc.close();
	}

}
