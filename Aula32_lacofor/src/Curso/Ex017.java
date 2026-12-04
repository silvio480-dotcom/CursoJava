package Curso;

import java.util.Scanner;

public class Ex017 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int soma = 0;
		int n, i;

		System.out.print("Digite um valor: ");	
		n = Integer.parseInt(sc.nextLine());

		for (i = 0; i <= n; i++) {

			soma += i;
			System.out.println("Soma:" + soma);
		}
		System.out.println("Soma:" + soma);
        sc.close();
	}

}
