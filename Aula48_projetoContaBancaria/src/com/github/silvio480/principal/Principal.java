package com.github.silvio480.principal;

import com.github.silvio480.modelo.ContaBancaria;

public class Principal {
	public static void main(String[] args) {

		// criando objeto do tipo carro
		// tipo - nome = new construtor da classe

		// Conta 1
		ContaBancaria cont = new ContaBancaria();

		cont.nome = "Silvoi";
		cont.numeroDaCont = "1";
		cont.agencia = "01";
		cont.saldo = 20000.0;

		// Conta 2

		ContaBancaria cont2 = new ContaBancaria();
		
		cont2.nome = "cida";
		cont2.numeroDaCont = "2";
		cont2.agencia = "01";
		cont2.saldo = 15000.0;
		 
		System.out.println("Nome: "+ cont.nome);

	}

}
