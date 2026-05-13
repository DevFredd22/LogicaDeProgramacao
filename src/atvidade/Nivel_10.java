package atvidade;

import java.util.Scanner;

public class Nivel_10 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		double []adicional = {0.0,20,15,10};
		System.out.println("Digite o valor da compra: ");
double compra = sc.nextDouble();

System.out.println("Qual regiao?\n(1)Norte\n(2)Nordeste\n(3)Sul\n");
int escolha = sc.nextInt();
if(escolha==1) {
	
	System.out.println("Adicional de +"+adicional[escolha]+"\nValor Final "+(compra+adicional[escolha]));
}
else if(escolha==2) {
	
	System.out.println("Adicional de +"+adicional[escolha]+"\nValor Final "+(compra+adicional[escolha]));

}
else {
	System.out.println("Adicional de +"+adicional[escolha]+"\nValor Final "+(compra+adicional[escolha]));

}		
	}

}
