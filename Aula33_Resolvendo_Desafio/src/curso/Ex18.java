package curso;

public class Ex18 {

	public static void main(String[] args) {

		int s = 0;

		// Dividendo / Divisor
		int dividendo = 1;

		for (int divisor = 1; divisor <= 50; divisor++) {

			s = s + (dividendo / divisor);
			System.out.println(dividendo+"/"+divisor+" ="+s);
          dividendo+= + 2 ;
          
		}
		System.out.println("Sequencia =" + s);
	}

}
