package NumberProgs;

public class SwapNumbers {

	public static void main(String[] args) {
		int n = 123;
		int i = 0;
		int temp = 0;
		do {

			i = n % 10;
			n = n / 10;

			temp = temp * 10 + i;

		} while (n > 0);

		
		
		System.out.println(temp);
	}

}
