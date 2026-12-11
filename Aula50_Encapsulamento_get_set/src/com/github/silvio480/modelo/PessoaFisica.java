package com.github.silvio480.modelo;

public class PessoaFisica {

	// variaveis de instância (atributos,campos)
	// modificador de acesso - tipo - nome da variável de instancia

	private String nome;
	private String sobrenome;
	private String cpf;
	private String telefone;
	private String email;
	
	//Get 
	// Retorna valor - get -> pegar 
	
	
	//Set
	// void - não retorna valor -> recebe parâmetro - configurar
	

	// Declaração de métodos
	// modificador de acesso - tipo de retorno - nome do metodo - parâmetro
	public void setNome(String nome) {
		this.nome = nome;
	}

	// Recuperar o nome
	// modificador de acesso - tipo - nome da variável de instancia
	public String getNome() {
		return nome;

	}
       // Sobre nome 
	public void setSobrenome(String sobrenome) {
		this.sobrenome = sobrenome;
	}

	public String getSobrenome() {
		return sobrenome;
	}
	
	   // cpf 
	public void setCpf (String cpf) {
		this.cpf = cpf; 
	}
	public String getCpf () {
		return cpf ;    
	}
	
	  //Telefone 
	public void setTelefone ( String telefone) {
		this.telefone = telefone ; 
	}
	public String getTelefone () {
		return telefone ; 
	}
	
	  // Email 
	public void setEmail (String email) {
		this.email = email; 
	}
	public String getEmail () {
		return email ; 
	}

}
