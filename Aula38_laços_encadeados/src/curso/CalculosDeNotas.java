package curso;

import java.util.Locale;
import java.util.Scanner;

public class CalculosDeNotas {
	public static void main(String[] args) {

		Locale.setDefault(Locale.US);

		Scanner sc = new Scanner(System.in);

		int i = 1; // representa o número de alunos
		double nota1, nota2, media;

		do {

			System.out.println("Aluno: " + i);
			System.out.print("Nota 1: ");
			nota1 = Double.parseDouble(sc.nextLine());

			while (nota1 < 0 || nota1 > 10) {
				System.out.print("Nota deve ser entre 0 e 10: ");
				nota1 = Double.parseDouble(sc.nextLine());

			}

			System.out.print("Nota 2: ");
			nota2 = Double.parseDouble(sc.nextLine());

			while (nota2 < 0 || nota2 > 10) {
				System.out.print("Nota deve ser entre 0 e 10: ");
				nota2 = Double.parseDouble(sc.nextLine());

			}

			// calcular a media
			media = (nota1 + nota2) / 2;
			System.out.println("Media: " + media + "\n");

			// incrementar de i

			i++;

		} while (i <= 3);

		System.out.println("Fim do programa:");
		sc.close();
	}

}
