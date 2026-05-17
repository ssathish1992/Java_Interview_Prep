import java.util.Scanner;

public class My_NthPrimeNumber {

	public static int factorial(int r) {
		int value = 1;
		while (r > 0) {
			value = value * r;
			r--;
		}

		return value;
	}

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);

		int n = 145;
		int n1 = n;
		int sum = 0;

		while (n > 0) {
			int reminder = n % 10;
			sum = sum + factorial(reminder);
			n = n / 10;

		}

		if (n1 == sum)

		{
			System.out.println("Peterson");
		} else {
			System.out.println("Non Peterson");
		}

	}

}
