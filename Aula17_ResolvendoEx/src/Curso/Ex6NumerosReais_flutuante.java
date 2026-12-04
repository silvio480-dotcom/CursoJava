package Curso;

import java.util.Locale;
import java.util.Scanner;

public class Ex6NumerosReais_flutuante {
	public static void main(String[] args) {
		
		Scanner flu = new Scanner(System.in);
		flu.useLocale(Locale.US);
		
	     double num1,num2; //soma,sub,mul,div; 
		
		System.out.print("Digite o primeiro numero: ");
		num1 =  flu.nextDouble(); 
		
		System.out.print("Digite o segundo numero ");
		num2 =  flu.nextDouble(); 
		
		 System.out.println("\nSoma = "+(num1+num2)+"\nSubtração ="+(num1-num2)+"\nMultiplicação= "+(num1*num2)+"\nDivião= "+(num1/num2));
		 
		flu.close(); 
	}
	}
