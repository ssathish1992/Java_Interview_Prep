import java.util.Scanner;

public class My_PrintTheArrayInOrderAndReverseOrder {

	public static void main(String[] args) {

		System.out.println("Enter the size of an Array");

		Scanner s = new Scanner(System.in);

		int size = s.nextInt();

		int[] a = new int[size];

		for (int i = 0; i < size; i++) {

			System.out.println("Enter the element");
			a[i] = s.nextInt();

		}

		for (int i = 0; i < a.length; i++) {
			if (i == 0) {
				System.out.println("List of Elements in Order");
			}

			System.out.println(a[i]);

		}

		for (int i = a.length - 1; i >= 0; i--) {
			if (i == a.length - 1) {
				System.out.println("List of Elements in Reverse Order");
			}

			System.out.println(a[i]);

		}

	}

}

/*

Algorithm
STEP 1: START
STEP 2: INITIALIZE arr[] = {1, 2, 3, 4, 5}
STEP 3: PRINT "Original Array:"
STEP 4: REPEAT STEP 5 for(i=0; i<arr.length ; i++)
STEP 5: PRINT arr[i]
STEP 6: PRINT "Array in reverse order"
STEP 7: REPEAT STEP 8 for(i= arr.length-1; i>=0; i--)
STEP 8: PRINT a[i]
STEP 9: END

*/