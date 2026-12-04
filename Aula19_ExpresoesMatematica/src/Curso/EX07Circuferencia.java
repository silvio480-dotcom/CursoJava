package Curso;

import java.util.Locale;
import java.util.Scanner;

public class EX07Circuferencia {
	public static void main(String[] args) {
		//Obj scanner - ler a entrada 
		
		Scanner entrada = new Scanner(System.in); 
		entrada.useLocale(Locale.US); 
		
		
		//Constante PI 
		//final double Pi = 3.14159 ; 
		
		double area, comprimento,raio; 
		
		System.out.print("Valor do raio? ");
		raio = entrada.nextDouble(); 
		area = Math.PI * Math.pow(raio, 2) ; 
		comprimento = 2 * Math.PI * raio ; 
		
		//Saida de dados 
		
		System.out.println("Area = " + area);
		System.out.println("Comprimento= "+ comprimento);
		
		entrada.close();
		
		
		
		
			
	}

}
