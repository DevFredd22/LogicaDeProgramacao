package atvidade;

import java.util.Scanner;

public class Nivel_13 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		double []preco = {0.0,5.80,4.20,6.10};		
		String []combustivel = {"","GASOLINA","ETANOL","DIESEL"};
	
		System.out.println("Escolha o Tipo de combustivel:\n(1)Gasolina\n(2)Etanol\n(3)Diesel");
		int indice = sc.nextInt();
		
		while(indice<1||indice>3) {
			
			System.out.println("Escolha uma das opções acima:");
			indice = sc.nextInt();
		}
		
		System.out.println("Valor Pago: ");
		double valor = sc.nextDouble();
		
		double TotalLitros = valor/preco[indice];
		
		System.out.printf("Combustivel:%s\nTotal em Litros:%.2f",combustivel[indice],TotalLitros);
		
		sc.close();
	}

}
