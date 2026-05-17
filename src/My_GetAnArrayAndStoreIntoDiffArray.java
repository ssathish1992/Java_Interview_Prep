import java.util.Scanner;

public class My_GetAnArrayAndStoreIntoDiffArray {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);

		int limit = s.nextInt();

		int[] a = new int[limit];

		for (int i = 0; i < limit; i++) {
			System.out.println("Enter the Element");
			a[i] = s.nextInt();
		}

		int[] b = new int[limit];

		for (int j = 0; j < a.length; j++) {
			b[j] = a[j];

		}

		for (int k = 0; k < b.length; k++) {
			System.out.println(b[k]);

		}
	}

}
