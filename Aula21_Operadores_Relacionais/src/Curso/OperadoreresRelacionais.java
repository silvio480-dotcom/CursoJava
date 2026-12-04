package Curso;

public class OperadoreresRelacionais {
public static void main(String[] args) {
	 // Declaração de variaveis 
	
		int num1= 7 , num2= 7 ; 
		boolean resultado; 
		
		
		resultado = num1 > num2 ; 
		System.out.println("Maior: "+ resultado);
		
		//maior ou igual >=
		resultado = num1 >= num2 ;
		System.out.println("Maior ou igual: "+ resultado);
		
		// mernor <
		resultado = num1 < num2 ; 
		System.out.println("Menor: "+ resultado);
		
		// menor ou igual <= 
		resultado = num1 <= num2 ;
		System.out.println("Menor ou igual: "+ resultado);
		
		// igual ==
		resultado = num1 == num2 ;
		System.out.println("Igual: "+ resultado);
		
		// Diferente 
		resultado = num1 != num2 ;
		System.out.println("Diferente: "+ resultado); 

}
}
