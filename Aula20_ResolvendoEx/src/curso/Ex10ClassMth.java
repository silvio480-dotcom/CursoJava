package curso;

import java.util.Locale;
import java.util.Scanner;

public class Ex10ClassMth {
	public static void main(String[] args) {
		
		Scanner ent = new Scanner(System.in); 
		ent.useLocale(Locale.US); 
		
		int bas=2,  bsMaior, bsMenor,altura; 
		double area ; 
		
	  System.out.print("Base maior: ");
	  bsMaior=ent.nextInt(); 
	  
	  System.out.print("Base menor: ");
	  bsMenor=ent.nextInt(); 
	  
	  System.out.print("Altura: ");
	  altura = ent.nextInt(); 
	  
	  
	  area = (bsMaior + bsMenor)/bas * altura ; 
	  
	  System.out.println("Valor da Área: "+area);
		
	  
	  ent.close();
	}

}
