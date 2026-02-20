package aula26;

import java.util.Locale;
import java.util.Scanner;

public class ParOuImpar { 
	
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		//obj do tipo Scanner
		Scanner sc = new Scanner(System.in);
		
		int valor;
		//entrada de dados
		System.out.print("Informe o Valor: ");
		valor = Integer.parseInt(sc.nextLine());
		
		if (valor % 2 == 0) {
			System.out.println("Este número: " + valor + " é par");
		}
		else {
			System.out.println("Este número: " + valor + " é impar");
		}
		
		
		System.out.print("Informe o Valor: ");
		valor = Integer.parseInt(sc.nextLine());
		
		//verificagar se o numero é par ou impar
		if (valor % 2 == 0) {
			System.out.println("Este número: " + valor + " é par");
		}
		else {
			System.out.println("Este número: " + valor + " é impar");
		}
	}

}
