import java.util.Scanner;

public class My_ListThePrimeNumber {

	public static void main(String[] args) {
		System.out.println("Enter the Limit number");

		Scanner s = new Scanner(System.in);

		int limit = s.nextInt();

		for (int i = 1; i <= limit; i++) {

			if (isPrime(i)) {
				System.out.println(i);
			}

		}

	}

	public static boolean isPrime(int num) {

		if (num <= 1) {
			return false;
		}
		if (num == 2) {
			return true;
		}
		if (num % 2 == 0) {
			return false;
		}

		for (int j = 3; j <= num / 2; j++) {
			if (num % j == 0)
				return false;
		}

		return true;
	}

}
