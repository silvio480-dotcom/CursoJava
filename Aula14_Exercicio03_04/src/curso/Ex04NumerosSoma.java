package curso;

import java.util.Scanner;

public class Ex04NumerosSoma {
	
	public static void main(String[] args) {
		
		// chamar e Instanciar classe 
		Scanner numeros = new Scanner (System.in); 
		// Atribuir objeto 
		int num1 , num2 ; //soma ; 
		
		// Entrada de dados e metodo 
		
		System.out.print("Digite primeiro numero: ");
		num1= numeros.nextInt();
		
		System.out.print("Digite segundo numero: ");
		num2= numeros.nextInt(); 
		
		//soma = num1 + num2 ; 
		
		// Saida de dados 
		//System.out.println("\nSoma = "+ soma );
		// Outra forma 
		//System.out.println("\nSoma = "+ num1 + num2);//62
		System.out.println("\nSoma = "+ (num1 + num2));
		//System.out.println(num1 + num2);// não tem texto 
		
		//numeros.close();
		//num1 = numeros.nextInt(); 
		
		
		
		numeros.close();
		
		
		
		
	}

}
