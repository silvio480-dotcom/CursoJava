package curso;

import java.util.Arrays;
import java.util.Random;

public class Ex027 {

	public static void main(String[] args) {

		int[] array = new int[50];
		Random random = new Random();

		int par = 0, impar = 0;
		int indicepar = 0, indiceimpar = 0;

		// gerar o array com os numeros aleatorios
		for (int i = 0; i < array.length; i++) {
			array[i] = 1 + random.nextInt(100);
			if (array[i] % 2 == 0) {
				par += 1;
			} else {
				impar += 1;

			}
		}
		// arrays par - impar
		int[] arraypar = new int[par];
		int[] arrayimpar = new int[impar];

		// percorrer o array e preencher arrays par e impar

		for (int i = 0; i < array.length; i++) {
			if (array[i] % 2 == 0) {
				arraypar[indicepar] = array[i];
				indicepar += 1;

			} else {
				arrayimpar[indiceimpar] = array[i];
				indiceimpar += 1;
			}

		}
		// Saida dos 3 Vetores
		System.out.println("\nArray\n");
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]);
		}
		System.out.println("\nPar\n");
		for (int i = 0; i < arraypar.length; i++) {
			System.out.println(arraypar[i]);

		}
		System.out.println("\nÍmpar\n");
		for (int i = 0; i < arrayimpar.length; i++) {
			System.out.println(arrayimpar[i]);

		}
		
		// ordenação dos valores dos vetores 
		// Class Arrays - Método sort 
		
		Arrays.sort(arraypar);
		Arrays.sort(arrayimpar); 
		
		System.out.println("\nOrdenados\n	");
		System.out.println("\nPar\n");
		for (int i = 0; i < arraypar.length; i++) {
			System.out.println(arraypar[i]);

		}
		System.out.println("\nÍmpar\n");
		for (int i = 0; i < arrayimpar.length; i++) {
			System.out.println(arrayimpar[i]);

		}
		
	}

}
