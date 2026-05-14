package atvidade5;

import java.util.Scanner;

public class Desafio_04 {
	
	public static void main(String[] args) {
		
	Scanner sc = new Scanner(System.in);
		
		String user = "admin";
		String att_User;
		int senha = 1234;
		int attempt;
		
		System.out.println("Digite o Usuario");
		att_User = sc.next();
		
		System.out.println("Digite a senha: ");
		attempt = sc.nextInt();
		
		if(att_User.contains(att_User) && attempt==senha) {
			
			System.out.println("Acesso Permitido!");
		}
		
		else {
			
			System.out.println("Acesso Negado");
		}
	
		sc.close();
	}

}
