package curso;

import java.util.Locale;
import java.util.Scanner;

public class Ex14CelsiusFahe {
	public static void main(String[] args) {
		 // configuração do locale 
		Locale.setDefault(Locale.US);
		// Objeto tipo scanner 
		Scanner sc = new Scanner(System.in); 
		
		// Declarar variavel 
		
		double c , f ; 
		
		//Entrada de dados 
		
		System.out.print("Valor em Celsius: ");
		c= Double.parseDouble(sc.nextLine()); 
		
		// Processamento 
		
		f = (9*c + 160 )/5 ; 
		
		// saida de dados 
		
		/*if (c == 20) {
			System.out.println(f+"F,temperatura ideal para experimento.");
		}
		if (c == 5) {
			System.out.println(f+"F,temperatura inapropriada para o experimento.");
		}
		if (c == 40){
			System.out.println(f+"F,temperatura inapropriada para o experimento.");
			
		}
		else {
			System.out.println("Digitou nem uma das alternativas ");
		} */
		
		// Saida 2 refatorando 
		
		if (f > 45 && f < 90 ) {
			System.out.println(f+"F,temperatura ideal para experimento.");
		}
		else {
			System.out.println(f+"F,temperatura inapropriada para o experimento.");
			}
		
		sc.close();
	}

}
