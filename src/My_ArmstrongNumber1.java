import java.util.Scanner;

public class My_ArmstrongNumber1 {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		int num = n;
		int sum = 0;

		do {
			int r = n % 10;

			sum = sum + r * r * r;
			n = n / 10;

		} while (n > 0);

		
		System.out.println(sum);
		if (num == sum) {
			System.out.println("Given number " + num + " is an Anagaram");

		} else {
			System.out.println("Given number " + num + " is not an Anagaram");
		}
	}
}


/*
Concept
1. Get the number 
2. store to diff variable
3. 	R


*/