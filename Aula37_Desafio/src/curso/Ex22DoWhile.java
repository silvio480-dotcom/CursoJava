package curso;

import java.util.Scanner;

public class Ex22DoWhile {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in); 
		
		int i=1 , n , soma=1 ; 
		
		System.out.print("Digite Fatorial : ");
		n= Integer.parseInt(sc.nextLine()); 
		
		
		do {
			
			soma*=i; //Soma = soma * i 
			
			 // Incremento 
			i++; 
			
		}while (i <= n ); // N fatorial fornecida pelo usuário 
		
		System.out.println(String.format("\nfatorial: %d!= %d",n,soma));
		sc.close();
	}

}
