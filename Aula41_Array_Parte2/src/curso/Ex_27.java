package curso;

import javax.swing.JOptionPane;

public class Ex_27 {

	public static void main(String[] args) {
		// declaraçao Variavel
		int[] num = new int[5]; // Vetor
		int media = 0; // Variavel para entrar com os dados da media
		// Entrada de dados

		for (int i = 0; i < num.length; i++) {
			num[i] = Integer.parseInt(JOptionPane.showInputDialog("Valor? "));
			media += num[i];
		}
		// Saida de dados

		for (int i : num) {
			System.out.println("Valor: " + i);

		}

		media /= num.length;
		JOptionPane.showMessageDialog(null,"Media :  "+ media);
	}

}
