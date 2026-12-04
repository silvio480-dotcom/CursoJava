package curso;

public class CondicionalAninhada {
	public static void main(String[] args) {
		
		int x = 3 , y = 7 ; 
		
		/** else oscilante 
		 *  O compilado java associa um else a insttução if imdiatamente anterior 
		 */
		
		/*if (x > 5) 
			if (y > 5)
				System.out.println("X e y são > 5");
			else 
				System.out.println(" y é  <= 5");*/
		
		// Com chavez a condição do primeiro if corresponte a else apos fechar a chave 
		
		if (x > 5) { 
			if (y > 5) {
				System.out.println("X e y são > 5");
		 }
			else {
				
			}
		}
			else {
				System.out.println(" x é  <= 5");
		}
		
	}

}
