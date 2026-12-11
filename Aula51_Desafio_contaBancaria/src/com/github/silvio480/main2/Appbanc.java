package com.github.silvio480.main2;

import com.github.silvio480.modulo2.Classbanc;

public class Appbanc {

	public static void main(String[] args) {
		
		Classbanc ct = new Classbanc(); 
		
		// Setters - Set valores 
		
		ct.setnome("Silvio");
		ct.setnumeroDaconta("01");
		ct.setAgencia("006");
		ct.setSaldo(2500);
		ct.setAtivo(true);
		
		// Getters - Pegar os Valores 
		
		System.out.println("Nome: "+ ct.getnome());
		System.out.println("Numero Da Conta: "+ ct.getnumeroDaconta());
		System.out.println("Agencia: "+ct.getAgencia() );
		System.out.println("Saldo: "+ct.getSaldo() );
		System.out.println("Ativo: "+ct.isAtivo() );
		
		// depositando valor na conta 
		
		//ct.depositar( 1000); 
		//System.out.println("\nNovo Saldo: "+ct.getSaldo() );
		
		ct.sacar(-500);
		System.out.println("Saldo da conta apos saque: "+ct.getSaldo());
	}
	
	
	

}
