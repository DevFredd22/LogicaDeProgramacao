package atvidade5;

import java.util.Scanner;

public class Desafio_02 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite o Usuario");
		String user = sc.next();
		
		System.out.println("Digite a senha");
		int senha = sc.nextInt();
		
		System.out.println("Usuario: "+user+"\nSenha: "+senha);
		
		sc.close();
	}
	
}
