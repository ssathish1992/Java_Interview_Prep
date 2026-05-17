import java.util.Scanner;

public class My_PrintEvenAndOddNumber {

	public static void main(String[] args) {

		System.out.println("Enter the limit");
		System.out.println();
		Scanner s = new Scanner(System.in);

		int limit = s.nextInt();

		int odd[] = new int[limit];
		int even[] = new int[limit];

		for (int i = 0; i <= limit-1; i++) {

			if (i % 2 == 0) {
				even[i] = i;
			} else {
				odd[i] = i;
			}

		}

		System.out.println("Odd number Series are " + odd.toString());
		
		
		for (int i = 0; i < odd.length; i++) {
			System.out.println(odd[i]);
		}
		
		
		System.out.println("even number Series are " + even.toString());
		
		for (int i = 0; i < even.length; i++) {
			System.out.println(even[i]);
		}
		
		
	}
}
