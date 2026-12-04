package curso;

public class OperadoresLogico {
	public static void main(String[] args) {
		
		
		boolean res; 
		
		res= !((4+3) != 17 ); 
		System.out.println("Primeiro: "+res);
		
		res= (4>3) && (4 != 2); 
		System.out.println("Segundo: "+res);
		
		res= (2*3 > Math.pow(2, 3)) ||  (2*3 == 6); 
		System.out.println("Terceiro: "+res);
		
		
	}

}
