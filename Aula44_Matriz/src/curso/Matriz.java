package curso;

import java.util.Arrays;
import java.util.Random;

public class Matriz {

	public static void main(String[] args) {

		Random random = new Random();

		// Declaração
		//double[][] notas = new double[5][10];

		//char[][] letras = { { 'a', 'b' }, { 'c', 'd' } };

		int numeros[][] = new int[5][8];
		
		// preencher com números aleatórios

		// linhas colunas

		for (int i = 0; i < numeros.length; i++) { // linha
			for (int j = 0; j < numeros[i].length; j++) {// coluna
				numeros[i][j] = 1 + random.nextInt(100);
				System.out.print(numeros[i][j] + "\t");
			}
			System.out.println();
		}

		// 2. Copiar tudo para um vetor 1D de 40 posições (5 * 8)
		int linhas = numeros.length;
		int colunas = numeros[0].length;
		int[] vetorAuxiliar = new int[linhas * colunas];

		int k = 0;
		for (int i = 0; i < linhas; i++) {
			for (int j = 0; j < colunas; j++) {
				vetorAuxiliar[k++] = numeros[i][j];
			}
		}

		// Ordenar o vetor inteiro de uma vez

		Arrays.sort(vetorAuxiliar);

		// criar matriz " alinhar " com o tamanho exato [5][8] e preencher ordenada

		int[][] alinhar = new int[linhas][colunas];
		k = 0;
		for (int i = 0; i < linhas; i++) {
			for (int j = 0; j < colunas; j++) {
				alinhar[i][j] = vetorAuxiliar[k++];
			}
		}

		// imprimir a matriz ordenada

		System.out.println("\nOrdenado○\n");
		for (int i = 0; i < alinhar.length; i++) {
			for (int j = 0; j < alinhar[i].length; j++) {
				
				System.out.print(alinhar[i][j] + "\t");
			}
			System.out.println();
			
		}
		
	}

}
