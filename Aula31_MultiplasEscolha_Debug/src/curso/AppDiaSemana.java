package curso;

public class AppDiaSemana {

	public static void main(String[] args) {

		int dia = 5;
		String diastring;

		switch (dia) {
		case 1:
			diastring = "Segunda-feira";
			break;
		case 2:
			diastring = "Terça-feira";
			break;
		case 3:
			diastring = "Quarta-feira";
			break;
		case 4:
			diastring = "Quinta-feira";
			break;
		case 5:
			diastring = "Sexta-feira";
			break;
		case 6:
			diastring = "Sabado";
			break;
		case 7:
			diastring = "Domingo";
			break;
		default:
			diastring = "Dia invalido";
			break;

		}
		System.out.println(diastring);

	}

}
