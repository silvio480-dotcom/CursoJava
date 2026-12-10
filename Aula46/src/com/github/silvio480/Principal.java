// Pacote 
package com.github.silvio480;
// import 
import com.github.silvio480.modelo.Carro;

public class Principal {
	public static void main(String[] args) {
		
		//System.out.println("Minha primeira classe ");
		//criando objeto do tipo carro 
		// tipo = nome = new construtor da classe 
		Carro carro = new Carro (); 
		carro.marca = "Vw"; 
		carro.modelo = "Nivus"; 
		carro.anoFabricação = 2024; 
		carro.cor = "Cinza"; 
		carro.preco =  119900.0; 
		
		
		
		// segundo objeto do tipo 
		Carro carro2 = new Carro(); 
		carro2.marca = "Chevrolet"; 
		carro2.modelo = "Onix "; 
		carro2.anoFabricação = 2023; 
		carro2.cor = "Prata"; 
		carro2.preco =  72500.0; 
		
		//carro 
		System.out.println("Carro - Marca: "+ carro.marca);
		//carro2
		System.out.println("Carro2 - Marca: "+ carro2.marca);
		
	}

}
