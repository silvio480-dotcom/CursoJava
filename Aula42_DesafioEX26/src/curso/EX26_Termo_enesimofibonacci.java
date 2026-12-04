package curso;

import javax.swing.JOptionPane;

public class EX26_Termo_enesimofibonacci {

	public static void main(String[] args) {

		int termos; // quantidade de termos da seq . fibonacci

		termos = Integer.parseInt(JOptionPane.showInputDialog("Quantos termos da sequência "));

		int a = 0, b = 1, c;
		int cont; // Contador

		System.out.println(a);
		System.out.println(b);

		// Proximo -> c = a + b
		
		for (cont = 0	 ; cont <= termos; cont ++) {
			c = a + b ; 
			System.out.println(c);
			a = b ; 
			b = c ; 
		} 
		

		

	}

}
