package Curso;

import java.util.Scanner;

public class Ex5NumerosInteiros {
	public static void main(String[] args) {
		
		Scanner nu = new Scanner(System.in); 
		
		int num1,num2,soma,sub,mut,div,resto;
		
		System.out.print("Digite primeiro numero: ");
		num1 = nu.nextInt();
		
		System.out.print("Digite segundo numero: ");
		num2 = nu.nextInt(); 
		
		soma = num1 + num2 ; 
		sub = num1 - num2 ; 
		mut = num1 * num2;
		div = num1 / num2 ; 
		resto = num1 % num2; 
		
	System.out.println("\nSoma= "+soma+"\nSub= "+sub+"\nMul= "+mut+"\nDivisão= "+div+"\nResto ="+resto);
	
	nu.close();
	
		
	}


}
