package atvidade;

import java.util.Scanner;

public class Nivel_1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		double numero_0 = 0.0;
		double numero_1 = 0.0;
		double resultado  = 0.0;
		int escolha;

		System.out.println("Digite o numero");
		numero_0 = sc.nextDouble();

		System.out.println("Digite o outro numero");
		numero_1 = sc.nextDouble();

		System.out.println("Digite a Operacao:\n(1)Soma\n(2)Subtração\n(3)Divisao\n(4)Multiplicação");
		escolha = sc.nextInt();

		while (escolha > 4 || escolha < 1) { 
		System.out.println("Erro!\nEscolha uma das opções acima");
		escolha = sc.nextInt();
		}

		if(escolha==1) {
		resultado = numero_0+numero_1;
		System.out.println("Resultado: "+resultado);
		}
		
		else if(escolha ==2) {
		resultado = numero_0-numero_1;
		System.out.println("Resultado: "+resultado);
		}

		else if(escolha ==3) {
		resultado = numero_0/numero_1;
		System.out.println("Resultado: "+resultado);
		}
		
		else {
		resultado = numero_0 *numero_1;
		System.out.println("Resultado: "+resultado);
		}
	
	}

}
