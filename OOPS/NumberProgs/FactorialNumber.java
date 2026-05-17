package NumberProgs;

public class FactorialNumber {

	static int sum = 1;

	public void recursiveFact(int n) {

		
		
		if(n>0) {
		sum = sum * n;
		recursiveFact(n - 1);
		}
		
		

	}

	public static void main(String[] args) {

	
		
		
		FactorialNumber f = new FactorialNumber();
		f.recursiveFact(10);
		
		System.out.println(sum);
		
		
		
		
		
		
		
		
		/*
		 * System.out.println(
		 * "==========================================================================")
		 * ;
		 * 
		 * int n = 5;
		 * 
		 * int total = 0; int value = 1;
		 * 
		 * for (int i = 1; i <= n; i++) {
		 * 
		 * value = value * i; total = value;
		 * 
		 * }
		 * 
		 * System.out.println(total);
		 */

	}
}

/*
 * 
 * 
 * int n = 4;
 * 
 * int sum = 1;
 * 
 * for (int i = 1; i <= n; i++) {
 * 
 * sum = sum * i;
 * 
 * }
 * 
 * System.out.println(sum);
 * 
 */