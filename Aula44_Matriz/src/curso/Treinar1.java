package curso;

import javax.swing.JOptionPane;

public class Treinar1 {

	public static void main(String[] args) {

		char[][] abc = new char[4][5];

		char letra = 'a';

		// preenchendo

		for (int i = 0; i < abc.length; i++) {
			for (int j = 0; j < abc[i].length; j++) {

				abc[i][j] = letra;
				letra++;
			}

		}

		// Exibindo
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 5; j++) {

				// System.out.print(abc[i][j] + " ");
				// JOptionPane.showMessag(null, abc[i][j]);
			}

		}
		exibir(abc);

		// Exemplo 2

		char[][] alfabeto = { { 'a', 'b', 'c', 'd', 'e' }, { 'f', 'g', 'h', 'i', 'j' }, { 'k', 'l', 'm', 'n', 'o' },
				{ 'p', 'q', 'r', 's', 't' } };

		for (int i = 0; i < alfabeto.length; i++) {
			for (int j = 0; j < alfabeto[i].length; j++) {

			}

		}
		exibir(alfabeto);

	}

	// Método auxiliar para imprimir qualquer matriz 4x4 sem repetir código
	public static void exibir(char[][] matriz) {
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {

				System.out.print(matriz[i][j] + " ");
			}
			System.out.println();
		}
     System.out.println();
	}

}
