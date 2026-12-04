package curso;

import java.util.Locale;
import java.util.Scanner;

public class Ex15_Condicional_aninhada {
	public static void main(String[] args) {
		
		// Confifuração local 
		Locale.setDefault(Locale.US);
		// OBJ Scanner ; 
		Scanner sc = new Scanner(System.in);  
		// Declarar Variaves 
		double nota1 ,nota2,media; 
		String  A ="A" , B="B" , C="C" , D="D" , E="E" ; 
		// Entrada de dados 
		System.out.print("Primeira nota: ");
		nota1= Double.parseDouble(sc.nextLine()); 
		System.out.print("Segunda nota: ");
		nota2= Double.parseDouble(sc.nextLine()); 
		// Processamento formula da medida 
		media= (nota1 + nota2)/2;  
		
		
		// saida de dados Condicional aninhada 
		if (media >= 9) {
			System.out.println(String.format("\nAluno aprovado\ncom nota %s\ncom media de %.1f ",A,media)); 
		} else if(media >8 && media <8.9) {
	        System.out.println(String.format("\nAluno aprovado\ncom nota %s\ncom media de %.1f ",B,media));
		} else if (media >7 && media <7.9) {
			System.out.println(String.format("\nAluno aprovado\ncom nota %s\ncom media de %.1f ",C,media));
		} else if (media >6 && media <6.9) {
			System.out.println(String.format("\nAluno ficou de recuperação\ncom nota %s\ncom media de %.1f ",D,media));
		} else {
			System.out.println(String.format("\nAluno reprovado\ncom nota %s \ncom media de %.1f ",E,media));
		}
			sc.close();
	}

}
