import java.util.Iterator;
import java.util.Scanner;

public class My_PrintTheOddAndEvenElementsInAnArray {

	public static void main(String[] args) {

		System.out.println("Enter the size of the Array");

		Scanner s = new Scanner(System.in);

		int size = s.nextInt();
		int[] a = new int[size];

		for (int i = 0; i < size; i++) {
			System.out.println("Enter the element");
			a[i] = s.nextInt();

		}

		for (int i = 0; i < a.length; i++) {
			if (a[i] % 2 != 0) {
				System.out.println(a[i]);

			}
		}

		for (int i = 0; i < a.length; i++) {
			if (a[i] % 2 == 0) {
				System.out.println(a[i]);

			}

		}

	}
}
