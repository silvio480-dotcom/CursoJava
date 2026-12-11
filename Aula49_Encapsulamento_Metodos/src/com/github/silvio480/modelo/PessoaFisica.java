package com.github.silvio480.modelo;

public class PessoaFisica {

	// variaveis de instância (atributos,campos)
	// modificador de acesso - tipo - nome da variável de instancia

	private String nome;
	private String sobrenome;
	private String cpf;
	private String telefone;
	private String email;

	// Declaração de métodos
	// modificador de acesso - tipo de retorno - nome do metodo - parâmetro
	public void guardarNome(String nome) {
		this.nome = nome;
	}

	// Recuperar o nome
	// modificador de acesso - tipo - nome da variável de instancia
	public String recuperarNome() {
		return nome;

	}
       // Sobre nome 
	public void guardarSobrenome(String sobrenome) {
		this.sobrenome = sobrenome;
	}

	public String recuperarSobrenome() {
		return sobrenome;
	}
	
	   // cpf 
	public void guardarCpf (String cpf) {
		this.cpf = cpf; 
	}
	public String recuperarCpf () {
		return cpf ;    
	}
	
	  //Telefone 
	public void guardarTelefone ( String telefone) {
		this.telefone = telefone ; 
	}
	public String recuperarTelefone () {
		return telefone ; 
	}
	
	  // Email 
	public void guardarEmail (String email) {
		this.email = email; 
	}
	public String recuperarEmail () {
		return email ; 
	}

}
