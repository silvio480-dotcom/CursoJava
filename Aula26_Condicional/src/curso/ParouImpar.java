package curso;

import java.util.Locale;
import java.util.Scanner;

public class ParouImpar {
	public static void main(String[] args) {
		
		// configuração do locale 
		Locale.setDefault(Locale.US);
		// Objeto do tipo Scanner 
		Scanner sc = new Scanner(System.in); 
		
		
		
		int valor ; 
		// entrada de dados 
		System.out.print("Informe um valor: ");
		valor = Integer.parseInt (sc.nextLine()); 
		
		// Verifica se o numero é par ou impar 
		if (valor % 2 == 0) {
			System.out.println(valor+" é par");
			}
		else {
			System.out.println(valor+" é impar");
		}
		
		
		
		
	sc.close();	
		
		
		
	}

}
