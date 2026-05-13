package atvidade;

import java.util.Scanner;

public class Nivel_5 {//ERRO

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Conversor de Moeda:");

		double valor, teste;
		
		double []real= {0.0,6.69,4.92,5.79};
		double libra = 6.69;
		double dolar = 4.92;
		double euro=5.79;;
		
		System.out.println("Digite o valor em real: ");
valor = sc.nextDouble();
teste = valor*real[1];

System.out.println(valor+""+teste);
	}
}
