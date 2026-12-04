package curso;

import java.util.Locale;
import java.util.Scanner;

public class PacienteDados {
	public static void main(String[] args) {
		
		
		/**
		 * Nome completo 
		 * e-mail e telefone de contato 
		 * idade, peso e altura 
		 */
		//config. do locale para a classe 
		
		Locale.setDefault(Locale.US);
		
		//Scanner 
		Scanner sc= new Scanner (System.in); 
		//Declaraçao das variaveis 
		String nomeCompleto , email , telefone; 
		int idade ; 
		double peso,altura; 
		//Entrada de dados 
		System.out.print("Nome Completo: ");
		nomeCompleto = sc.nextLine(); 
		
		System.out.print("E-mail: ");
		email= sc.nextLine();
		
		System.out.print("Telefone: ");
		telefone = sc.nextLine();
		
		System.out.print("Idade: ");
		idade = Integer.parseInt (sc.nextLine());
		
		System.out.print("Peso: ");
		peso = Double.parseDouble(sc.nextLine()); 
		
		System.out.print("Altura: ");
		altura = Double.parseDouble(sc.nextLine());
		
		// Saida de dados 
		
		System.out.println("Nome: "+nomeCompleto);
		System.out.println("E-mail: "+email+" Telefone: "+telefone);
		System.out.println("Idade: "+idade+" Peso: "+ peso +" Altura: "+ altura );
		
		sc.close();
		
		
	}

}
