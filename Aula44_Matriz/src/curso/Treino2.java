package curso;

public class Treino2 {
	public static void main(String[] args) {
		// ==========================================
		// FIGURA A: Quadrado preenchido (4x4)
		// ==========================================
		System.out.println("a)");
		char[][] figuraA = new char[4][4];

		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				figuraA[i][j] = '*';
			}
		}
		exibirMatriz(figuraA);

		// ==========================================
		// FIGURA B: Borda de quadrado (4x4)
		// ==========================================
		System.out.println("\nb)");
		char[][] figuraB = new char[4][4];

		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				// Preenche com '*' apenas na primeira/última linha ou primeira/última coluna
				if (i == 0 || i == 3 || j == 0 || j == 3) {
					figuraB[i][j] = '*';
				} else {
					figuraB[i][j] = ' '; // Espaço vazio no meio
				}
			}
		}
		exibirMatriz(figuraB);

		// ==========================================
		// FIGURA C: Triângulo retângulo (4x4)
		// ==========================================
		System.out.println("\nc)");
		char[][] figuraC = new char[4][4];

		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				// Preenche com '*' quando o índice da coluna for menor ou igual ao da linha
				if (j <= i) {
					figuraC[i][j] = '*';
				} else {
					figuraC[i][j] = ' ';
				}
			}
		}
		exibirMatriz(figuraC);
	}

	// Método auxiliar para imprimir qualquer matriz 4x4 sem repetir código
	public static void exibirMatriz(char[][] matriz) {
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				System.out.print(matriz[i][j] + " ");
			}
			System.out.println();
			System.out.println("Treino2.exibirMatriz()");
		}
	}

}
