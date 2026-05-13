package atvidade;

import java.util.Scanner;

public class Nivel_20 {
	
	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);

	        int horas;
	        char tipo;
	        double valorTotal = 0;

	        System.out.print("Digite a quantidade de horas: ");
	        horas = sc.nextInt();

	        System.out.println("\nTipos de veículo:");
	        System.out.println("M - Moto");
	        System.out.println("C - Carro");
	        System.out.println("O - Ônibus");

	        System.out.print("Digite o tipo do veículo: ");
	        tipo = sc.next().toUpperCase().charAt(0);

	        switch (tipo) {

	            case 'M':
	                valorTotal = horas * 5;
	                break;

	            case 'C':
	                valorTotal = horas * 10;
	                break;

	            case 'O':
	                valorTotal = horas * 20;
	                break;

	            default:
	                System.out.println("Tipo de veículo inválido.");
	                sc.close();
	                return;
	        }

	        System.out.printf("Valor total: R$ %.2f\n", valorTotal);

	        sc.close();
	    }
	}


