package atvidade2;

import java.util.Scanner;

public class atv9 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite um numero inteiro");
		int N = sc.nextInt();
		
		for(int limite=0;limite<=N;limite++)
		{
			System.out.println(limite);
		}		
		sc.close();
	}

}
