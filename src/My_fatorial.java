
public class My_fatorial {

	public static void main(String[] args) {

		/*
		 * 
		 * 1. get the number 2.
		 * 
		 * 
		 * 
		 * 
		 */

		int n = 1;
		int sum = 1;
		if (n == 0) {
			sum = 1;
		}

		for (int i = 1; n >= i; i++) {
			sum = sum * i;
		}

		System.out.println("Sum-->" + sum);

	}
}
