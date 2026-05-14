package atvidade5;

import java.util.Scanner;

public class Desafio_08_09_10 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		String user = "admin";
		String att_user;
		int atttempt;
		int senha = 123;
		
		int tentativas =3;
		
		System.out.println("Digite o Nome do Usuario: ");
		att_user = sc.next();
		System.out.println("Digite a senha de acesso: ");
		atttempt = sc.nextInt();
		
		while(!att_user.contains(user) || atttempt!=senha) {
		tentativas--;
		System.out.println("Numero de Tentativas Restantes("+tentativas+")");
		System.out.println("Usuario ou senha Invalidos, tente novamente!\n\nDigite o Nome do Usuario: ");
		att_user = sc.next();
		System.out.println("Digite a senha de acesso: ");
		atttempt = sc.nextInt();
		
		if(tentativas ==0) {
			
			System.out.println("Voce Esgotou seu limite de tentativas");
		
		System.exit(tentativas);
		}
		
	
		
		
			
		}
		
		System.out.println("Acesso Permitido\n Resposta Referente a Questão 9->Os logins e senhas são importantes pois permitem a verificação dupla de um valor, permitindo mais controle");
		System.out.println("Resposta referente a questão 10\nR->Uma seguestão para melhoria de segurança seria a a autenticação de dois fatores através de um email vinculado a esse login");
		sc.close();
		
		
	}

}
