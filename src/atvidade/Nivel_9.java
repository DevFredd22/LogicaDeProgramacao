package atvidade;

import java.util.Scanner;

public class Nivel_9 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		double salario;
		double []Aumento = {0,12,8,5};
		double novoSalario;
		
		System.out.println("Digite seu salario");
		salario = sc.nextDouble();
		
		System.out.println("Qual o seu Setor?\n(1)TI\n(2)RH\n(3)ADM");
		int escolha = sc.nextInt();
		
		if(escolha==1) {
			novoSalario=(Aumento[1]/100*salario)+salario;
			System.out.println("Salario atualizado: "+novoSalario);
		}
		
		else if(escolha==2) {
			novoSalario=(Aumento[2]/100*salario)+salario;
			System.out.println("Salario atualizado: "+novoSalario);
			
			
		}
		
		else {
			novoSalario=(Aumento[3]/100*salario)+salario;
			System.out.println("Salario atualizado: "+novoSalario);
			
			
		}
		
	}
	
}
