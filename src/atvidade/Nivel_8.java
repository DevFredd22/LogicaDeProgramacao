package atvidade;

import java.util.Scanner;

public class Nivel_8 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
	System.out.println("Digite a media da primeira unidade");
	double av1 = sc.nextDouble();
	System.out.println("Digite a media da Segunda Unidade");
	double av2 = sc.nextDouble();
	
	double result = (av1+av2)/2;
	double resultPonderado = (av1*2+av2*3)/5;
	System.out.println("Media Simples: "+result);
	System.out.println("Media Ponderada: "+resultPonderado);

	}

}
