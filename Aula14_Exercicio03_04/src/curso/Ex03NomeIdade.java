package curso;

import java.util.Scanner;

public class Ex03NomeIdade {
	
	public static void main(String[] args) {
		
		// instanciar um objeto da classe Scanner 
		// criar um objeto
		Scanner sc = new Scanner (System.in); 
		// Variáveis 
		String nome ; 
		String Sobrenome; 
		int  idade ; 
		
		// Entrada de dados 
		
		System.out.print("Digite Seu nome: ");
		nome = sc.nextLine();
		
		System.out.print("Digite seu sobre nome: ");
		Sobrenome = sc.nextLine();
		
		System.out.print("Digite sua idade: ");
		idade = sc.nextInt(); 
		
		// Saida de dados 
		 
		System.out.println("Seu nome é "+	nome+""+Sobrenome+"e você tem "+idade+" anos .");
		
		
		
		sc.close();
		
		
	}
	

}
