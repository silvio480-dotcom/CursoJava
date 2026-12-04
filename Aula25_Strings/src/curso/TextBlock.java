package curso;

import java.util.Locale;

public class TextBlock {
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		
		String menssagem = """
				Olá mundo Java!
				Este é o novo recurso Text Block
				
				Vamos ver como fica nossa mensagem ? 
				""" ; 
		
		System.out.println(menssagem);
		
		String str = "Java"; 
		int dia = 20 ; 
		String mes = "Julho"; 
		double valor = 25.654 ; 
		
		String saida = """
				Olá %s. 
				Hoje é dia %d do mês de %s. 
				O valor é R$ %.2f 
				""".formatted(str,dia,mes,valor); 
		
		System.out.println(saida);
	}

}
