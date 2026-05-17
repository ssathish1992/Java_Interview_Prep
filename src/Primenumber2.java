import java.io.InputStream;
import java.util.Iterator;
import java.util.Scanner;

public class Primenumber2 {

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

		int count = 0;

		// Iterate from 1 up to 'num' to identify prime numbers
		for (int i = 1; i <= n; i++) {
			count = 0; // Reset counter for each 'i'

			// Check for divisibility from 2 up to i/2
			for (int j = 2; j <= i / 2; j++) {
				if (i % j == 0) {
					count++; // Increment if 'i' is divisible by 'j'
					break; // Exit loop if a divisor is found
				}
			}

			// If the count is 0, 'i' is prime
			if (count == 0) {
				System.out.println(i); // Output the prime number
			}
		}
	}
}
