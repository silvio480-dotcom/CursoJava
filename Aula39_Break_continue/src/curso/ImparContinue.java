package curso;

public class ImparContinue {
	public static void main(String[] args) {

		int x;
		for (x = 1; x < 100; x++) {
			if (x % 2 == 0) {
				/* System.out.println(x + " é par "); */ continue;
			}
			System.out.println(x + " é impar");

		}

	}

}
