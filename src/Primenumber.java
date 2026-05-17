import java.io.InputStream;
import java.util.Scanner;

public class Primenumber {

	public static void main(String[] args) {
		/*
		 * Zero is neither prime nor composite. A composite number must have a finite
		 * number of factors. One is also neither prime nor composite. 1 has only one
		 * factor, which is itself. It doesn't satisfy the definition of both prime and
		 * composite numbers, so it cannot be a prime or composite number.
		 */

		// Checking given number is prime or not

		System.out.println("Enter a number");
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();

		if (n == 0 || n == 1) {
			System.out.println("Given number " + n + " is prime");
		}
		int flag = 0;

		for (int i = 2; i < n / 2; i++) {

			if (n % i == 0) {

				flag++;
				break;
			}

		}
		if (flag > 0) {
			System.out.println("Given number " + n + " is not prime");
		} else {
			System.out.println("Given number " + n + " is prime");
		}
	}
}