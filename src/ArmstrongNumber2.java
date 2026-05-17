import java.util.Scanner;

public class ArmstrongNumber2 {

	public static void main(String[] args) {
		System.out.println("Enter the Number");
		Scanner s = new Scanner(System.in);
		int n1 = s.nextInt();
		int n = n1;
		int sum = 0;

		do {
			int r = n % 10;

			sum = sum + (r * r * r);
			System.out.println("sum " + sum);
			n = n / 10;
		} while (n > 0);

		if (n1 == sum) {
			System.out.println("Armstrong number");
		} else {
			System.out.println("Not a Armstrong number");
		}

	}

}
