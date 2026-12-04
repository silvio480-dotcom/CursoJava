package curso;

import java.util.Locale;
import java.util.Scanner;

public class Ex09ClassMth {
	public static void main(String[] args) {
		
		// Chamando class e criando obj 
		Scanner ent = new Scanner(System.in); 
		ent.useLocale(Locale.US); 
		
		// Declarando Variveis 
		
		
		double  a=4 , b=3 , raio , volume; 
		final double c=3 ; //Pi = 3.14159 ; 
	   
		// Entradada de dados 
		
		System.out.print("Digite o raio: ");
		raio= ent.nextDouble(); 
		
		//volume = a/b * Pi * raio * raio *raio ; 
		volume = a/b * Math.PI*Math.pow(raio, c); 
		
		System.out.println("Volume: "+ volume);
		
		ent.close(); 
		
		
		
		
		
		
	}

}
