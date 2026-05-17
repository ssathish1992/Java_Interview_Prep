import java.util.Iterator;
import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		System.out.println("Enter a Number");
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();

		int sum = 1;

		for (int i = 1; i <= n; i++) {

			sum = sum * i;
		}

		System.out.println("Factorial of " + n + " is " + sum);

	}

}
