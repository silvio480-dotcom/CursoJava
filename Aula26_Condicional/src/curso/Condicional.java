package curso;

import java.util.Locale;

public class Condicional {
	public static void main(String[] args) {
		// Configuração Locale 
		
		Locale.setDefault(Locale.US);
		
		// Condicional 
		
		int idades = 11 ; 
		
		// condicional simples 
		// se -> if 
		
		/*if (idade != 10) {
			
			//System.out.println("Idade igual a 10");
				
		}*/
		
		// condicional composta 
		// se - senão -> if - else 
		if (idades == 10 ) {
			
			System.out.println("Idade igual a 10 ");
				
		}
		else {
			System.out.println("Idade não igual a 10");
			
		}
		
		// continuação do codigo depois do if 
		System.out.println("Depois da condicional");
		
	}

}
