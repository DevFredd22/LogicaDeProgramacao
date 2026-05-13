package atvidade;

import java.util.Scanner;

public class Nivel_12 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int    []quantidade = {0,          12,           3,      14};
		double [] Preco     = {0.0   ,   35.0,        25.0,    18.0};
	    String [] Produto   = {"Nulo","Pizza","Hamburguer","Salada"};
		int indice;
		String mensagem;
		
		
		System.out.println("Digite o Id Referente ao Produto:\n(1)Pizza\n(2)Hamburguer\n(3)Salada");
		indice = sc.nextInt();
		
		while(indice<1||indice>4) {
			
			System.out.println("Digite um Id Referente ao menu:");
			indice = sc.nextInt();
		}
		double subtotal = quantidade[indice]*Preco[indice];

		System.out.println("Produto:"+Produto[indice]+"\nPreco:"+Preco[indice]+"\nQuantidade:"+quantidade[indice]+"\nTotal: "+subtotal);
		
		sc.close();
	}

	
}
