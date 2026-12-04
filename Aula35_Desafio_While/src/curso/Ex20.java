package curso;

import java.util.Locale;
import java.util.Scanner;

public class Ex20 {
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		
		Scanner sc = new Scanner(System.in); 
		System.out.print("Digite um numero: ");
		int num = Integer.parseInt(sc.nextLine()); 
		int soma = 0; 
		
		while (num != 0 && soma <= 0) {
			
			 soma+= num; // soma=soma + num
			System.out.println("Soma: "+soma);
			System.out.print("Digite um numero: ");
			num = Integer.parseInt(sc.nextLine());
			
			
		}
		System.out.println("Total da Soma = "+soma);
		sc.close();
	}

}
