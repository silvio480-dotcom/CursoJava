package curso;

import java.util.Locale;
import java.util.Scanner;

public class EX12Desafio {
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		
		Scanner sc = new Scanner(System.in); 
		
		// Declaração Variavel 
		
		String nome,descrição ; 
		int id , Qt  ; 
		double pru,prt,vtx,vtcomp,tx  ;
		
		// Entrada de dados 
		
		System.out.print("Id: ");
		id= Integer.parseInt(sc.nextLine()); 
		
		System.out.print("Nome: ");
		nome= sc.nextLine(); 
		
		System.out.print("Descrição: ");
		descrição=sc.nextLine(); 
		
		System.out.print("Quantidade: ");
		Qt= Integer.parseInt(sc.nextLine()); 
		
		System.out.print("Preço unitario: ");
		pru= Double.parseDouble(sc.nextLine());
		
		System.out.print("Taxa de imposto: ");
		tx= Integer.parseInt(sc.nextLine()); 
		
		//Processamento 
		
		prt= pru*Qt ; 
		vtx= (prt*tx)/100 ;
		vtcomp= prt + vtx ; 
		
		// Saida de dados 
		
		System.out.println("\n\nProduto: "+id+","+nome);
		System.out.println("Descrição : "+descrição);
		System.out.println("Quatidade: "+Qt);
		System.out.println("Preço unitario R$: "+pru);
		System.out.println("Preço total R$: "+prt);
		System.out.println("Valor do imposto R$: "+vtx);
		System.out.println("Valor total da compra R$: "+vtcomp);
		
		sc.close();
		
		
		
		
		
		
		
	}

}
