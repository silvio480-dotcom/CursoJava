package curso;

import java.util.Scanner;

public class Ex02NomeCompleto {
	
	public static void main(String[] args) {
		
		//objeto Scanner 
		Scanner teclado = new Scanner(System.in);
		//variavel do tipo String 
		String nomeCompleto; 
		
		System.out.print("Digite seu nome Completo: ");
		nomeCompleto = teclado.nextLine();
		
		// Saida 
		
		System.out.println("Olá, " + nomeCompleto+ " Você esta no curso de java para iniciandtes");
		
		
	}

}
