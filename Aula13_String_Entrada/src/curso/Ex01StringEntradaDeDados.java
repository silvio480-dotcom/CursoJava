package curso;

import java.util.Scanner; 

public class Ex01StringEntradaDeDados {
  
  public static void main (String[] args) {
	  
	  //Declaração de variaveis string 
	  String nome ; 
	  String sobrenome; 
	  //Entrada de dados - scanner 
	  // Declaração do objeto 
	  Scanner teclado ; 
	  //CONTRUI O OBJETO 
	  teclado = new Scanner (System.in); 
	  
	  System.out.print("Digite seu nome: ");
	  //Receba a entrada de dados 
	  nome = teclado.next(); 
	  System.out.print("Digite seu Sobrenome: " );
	  sobrenome = teclado.next() ;  
			 
	  System.out.println (nome + " "+ sobrenome); 
	  
			    
	  
  }
}
