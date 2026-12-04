package curso;

import java.util.Scanner;

public class EX22DowhileDecresente {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int  n, fatorial = 1;

		System.out.print("Digite Fatorial : ");
		n = Integer.parseInt(sc.nextLine());

		if (n==0) {
			fatorial = 1; 
		}else {
			do {
				
				fatorial = fatorial * n; 
				
				n--; 
				
			}while (n>0); 
		}
		System.out.println(String.format("\nfatorial: %d!= %d",n,fatorial));
		sc.close();
	}

}
