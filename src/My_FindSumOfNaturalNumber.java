import java.util.Iterator;
import java.util.Scanner;

public class My_FindSumOfNaturalNumber {

	public static void main(String[] args) {

		System.out.println("Enter the limit");
		System.out.println();
		Scanner s = new Scanner(System.in);

		int limit = s.nextInt();
		int sum = 0;

		for (int i = 0; i <= limit; i++) {

			sum = sum + i;

		}

		System.out.println("The Total is " + sum);

	}
}
