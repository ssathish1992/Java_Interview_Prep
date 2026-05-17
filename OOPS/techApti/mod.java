package techApti;

import java.util.Scanner;

public class mod {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in); // System.in is a standard
		System.out.print("Enter first number- ");
		int a = sc.nextInt();

		for (int j = 1; j < a; j++) {

			System.out.println("value for " + a + " % " + j + "-------------->  " + a / j);
		}

	}

}
