package com.github.silvio480.modulo2;

public class Classbanc {

	// variaveis de instância (atributos,campos)
	// modificador de acesso - tipo - nome da variável de instancia

	private String nome;
	private String numeroDaConta;
	private String agencia;
	private double saldo;
	private Boolean ativo;

	// nome
	public void setnome(String nome) {
		this.nome = nome;
	}

	public String getnome() {
		return nome;
	}

	// Numero da conta
	public void setnumeroDaconta(String numeroDaconta) {
		this.numeroDaConta = numeroDaconta;
	}

	public String getnumeroDaconta() {
		return numeroDaConta;
	}

	// Agencia
	public void setAgencia(String agencia) {
		this.agencia = agencia;
	}

	public String getAgencia() {
		return agencia;
	}

	// Double
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public double getSaldo() {
		return saldo;
	}

	// Boolean Ativo
	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	public Boolean isAtivo() {
		return ativo;
	}

	// Nosso métodos

	public void depositar(double valor) {
		if (valor <= 0) {
			System.out.println("\nValor para deposito invalido! ");
			return;
		}
		if (!ativo) {
			System.out.println("Conta inativa! ");
			return;
		}
		saldo = saldo + valor;

	}

	public void sacar(double valor) {
		if (valor <= 0) {
			System.out.println("Valor de saque invalido! ");
			return;
		}
		if (saldo < valor) {
			System.out.println("Saldo insufuciante");
			return; 
		}

		if (!ativo) {
			System.out.println("Conta inativa! ");
			return;
		}

		saldo = saldo - valor;

	}

}
