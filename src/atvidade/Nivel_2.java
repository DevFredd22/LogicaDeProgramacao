package atvidade;

import java.util.Scanner;

public class Nivel_2 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Conversor de Temperatura\nDigite o Valor Para Conversão:");
	    double celsion = sc.nextDouble();
	
     	System.out.println("Fahrenheit: "+farhrenheit(celsion)+"F");
	    System.out.println("Kelvin: "+kelvin(celsion)+"K");
	
	}
	
	public static double farhrenheit(double celsion) { return (celsion*1.8)+32;}
	
	public static double kelvin(double celsion)      { return celsion+273.15;}

}
