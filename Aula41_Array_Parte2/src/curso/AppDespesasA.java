package curso;

import java.util.Locale;
import java.util.Scanner;

import javax.swing.JOptionPane;  

public class AppDespesasA {
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in); 
		
		double [] despesas = new double [4]; 
		
		// entrada 
		 for (int i=0 ; i <despesas.length;i++) {
			 
			 //System.out.print("Valor da despesa: ");
			  
			 despesas[i]= Double.parseDouble(JOptionPane.showInputDialog("Valor da despesa:R$ ")); 
		 }
		 double valorTotal = 0; 
		 
		// saida 
		 for (double desp: despesas) {
			   valorTotal += desp; 
			 System.out.println("R$ "+desp);
			 
		 }
		 // saida de dados 
		 JOptionPane.showMessageDialog(null, "Valor total das despesas: R$ "+ valorTotal);
		 sc.close();
	}

}
