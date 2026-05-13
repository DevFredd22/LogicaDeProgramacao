package atvidade;

import java.util.Scanner;

public class Nivel_3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		String Cliente[] = { "Nulo", "Comum", "Premium", "Vip" };
		double porcentagem[] = { 0.0, 5, 10, 15 };

		System.out.println("Digite o nome do produto:");
		String nome = sc.next();
		
		System.out.println("Digite o preco do produto");
		double preco = sc.nextDouble();
		
		System.out.println("Qual Id Do cliente?\n(1)Comum\n(2)Premium\n(3)Vip");
		int indice = sc.nextInt();
		
		double desconto = (porcentagem[indice]/100)*preco;
		double precoFinal = preco-desconto;
		
		System.out.println("O Valor Inicial do produto é: " + preco + "\nCom o desconto fica: " + precoFinal);

	}

}
