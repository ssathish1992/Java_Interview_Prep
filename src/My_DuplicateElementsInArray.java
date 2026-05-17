import java.util.Scanner;

public class My_DuplicateElementsInArray {

	public static void main(String[] args) {

		System.out.println("Enter the Size of the Array");

		Scanner s = new Scanner(System.in);

		int size = s.nextInt();

		int[] a = new int[size];

		for (int i = 0; i < size; i++) {
			System.out.println("Enter the Element");
			a[i] = s.nextInt();

		}

		for (int j = 0; j < a.length; j++) {
			for (int k = j + 1; k < a.length; k++) {

				if (a[j] == a[k]) {
					System.out.println();
					System.out.println();
					System.out.println(a[k]);

				}
							}

		}

	}
}
