package com.github.silvio480.main;

import com.github.silvio480.modelo.PessoaFisica;

public class App {

	public static void main(String[] args) {

		// criando objeto do tipo carro
		// tipo - nome = new construtor da

		// Pessoa fisica 1

		PessoaFisica pessoa = new PessoaFisica();

		pessoa.setNome("Silvio");
		String nomeRecebido2 = pessoa.getNome();
		System.out.println("Nome: " + nomeRecebido2);

		pessoa.setSobrenome("Aparecido");
		System.out.println("Sobrenome: " + pessoa.getSobrenome());

		pessoa.setCpf("321321321");
		System.out.println("Cpf: " + pessoa.getCpf());

		pessoa.setTelefone("32264806");
		System.out.println("Telefone: " + pessoa.getTelefone());

		pessoa.setEmail("silvio@gmail");
		System.out.println("Email: " + pessoa.getEmail());

		/*
		 * pessoa.nome = "Silvio"; pessoa.sobrenome = "Aparecido"; pessoa.cpf =
		 * "321321321"; pessoa.telefone = "32264806"; pessoa.email = "silvio@gmail";
		 * 
		 * System.out.printf("Pessoa Fisica 1: "+pessoa.nome)
		 */

	}

}
