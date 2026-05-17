import java.util.Iterator;
import java.util.Scanner;

public class My_Shiftleft {

	public static void main(String[] args) {

		System.out.println("Enter the size of the array");

		Scanner s = new Scanner(System.in);
		int limit = s.nextInt();
		int[] a = new int[limit];

		for (int i = 0; i < limit; i++) {

			System.out.println("Enter the element");
			a[i] = s.nextInt();

		}

		System.out.println("Enter the LeftShift count");

		int leftshifCount = s.nextInt();

		int temp = 0;
		int n = 0;
		int j = 0;

		for (int i = 1; i <= leftshifCount; i++) {

			temp = a[0];
			for (j = 0; j < a.length-1; j++) {

				a[j] = a[j + 1];

			}
			a[j] = temp;

		}

		System.out.println("new left shifted Array");

		for (int i = 0; i < a.length; i++) {

			System.out.println(a[i]);

		}

	}
}
