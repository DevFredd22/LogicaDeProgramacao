package atvidade;

import java.util.Scanner;

public class Nivel_7 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		double lado1,lado2, altura,area,base;
		
		System.out.println("Digite o valor dos lados do quadrado");
		lado1 = sc.nextDouble();
	
		area = lado1 *lado1;
		System.out.println("A area do quadrado é: "+area+" cm");

		System.out.println("Digite o valor dos lados do retangulo");
lado1 = sc.nextDouble();
System.out.println("Outro lado");
lado2 = sc.nextDouble();
area = lado1 *lado2;
System.out.println("A area do retangulo é: "+area+" cm");

System.out.println("Digite o valor da base do triangulo");

base = sc.nextDouble();

System.out.println("Digite a altura");
altura = sc.nextDouble();
area =base*altura/2;
System.out.println(area);

		
		
		
		
	}

}
