package atvidade5;

import java.util.Scanner;

public class Desafio_07 {
	
	public static void main(String[] args) {
		
Scanner sc = new Scanner(System.in);
		
		String user = "admin";
		String att_User;
		int senha = 1234;
		int attempt;
		int tentativas =0;
		
		System.out.println("Digite o Usuario");
		att_User = sc.next();
		
		System.out.println("Digite a senha: ");
		attempt = sc.nextInt();
	
		
		while(!att_User.contains(user) || attempt!=senha) {
			tentativas++;
			System.out.println("Acesso Negado--------------------"+tentativas+"Tentativas\n");
		
			System.out.println("Digite o Usuario");
			att_User = sc.next();
			
			System.out.println("Digite a senha: ");
			attempt = sc.nextInt();
		
		if(tentativas==3) {
			
			System.out.println("Conta Bloqueada devido ao excesso de tentativas");
		}
		}
	
		System.out.println("Acesso Permitido");
	}

}
