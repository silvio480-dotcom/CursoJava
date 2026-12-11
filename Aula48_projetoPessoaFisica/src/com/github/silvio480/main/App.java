package com.github.silvio480.main;

import com.github.silvio480.modelo.PessoaFisica;

public class App {

	public static void main(String[] args) {

		// criando objeto do tipo carro
		// tipo - nome = new construtor da 

		// Pessoa fisica 1
		
		PessoaFisica  pessoa = new PessoaFisica(); 
		
		pessoa.nome = "Silvio";
		pessoa.sobrenome = "Aparecido";
		pessoa.cpf = "321321321"; 
		pessoa.telefone = "32264806"; 
		pessoa.email = "silvio@gmail"; 
		
		System.out.printf("Pessoa Fisica 1: "+pessoa.nome);
		
		// Pessoa fisica 2
		
		PessoaFisica pessoa2 = new PessoaFisica(); 
		
		pessoa2.nome = "Cida";
		pessoa2.sobrenome = "Castelo";
		pessoa2.cpf = "432568"; 
		pessoa2.telefone = "454654"; 
		pessoa2.email = "cida@gmail"; 
		
		System.out.println("Pessoa Fisica 2: "+pessoa.nome);
		
		

	}

}
