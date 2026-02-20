package aula26;

import java.util.Locale;

public class aula26 {
	
	public static void main(String[] args) {
		// conf. do Locale
		Locale.setDefault(Locale.US);
		
		int idade = 10;
		
		
		//condicional simples
		// se -> if
		
		if(idade != 10) {
			System.out.println("Idade igual a 10");
		}
		//condicional composta
		//se - senão _> if - else
		
		if(idade == 11) {
			System.out.println("Idade igual a 10");
		}
		else {
			System.out.println("Idade não é igual a 10");
		}
		//continuação do código depois do if
		System.out.println("Depois da condicional");
	}

}
