import java.util.Arrays;
import java.util.Scanner;

public class PracticeArea {

	public boolean isAutomorpic(int n) {
		int sqr = n * n;
		while (n > 0) {
			if (n % 10 != sqr % 10) {
				return false;
			}
			n = n / 10;
			sqr = sqr / 10;

		}
		return true;
	}

	public static void main(String[] args) {

		/*
		 * Cocept 1. get number squar it module by 10 the number and squared number if
		 * return false if both are not matchig devide both number by 10 do the loop
		 */

		System.out.println("Enter the number");
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();

		PracticeArea p = new PracticeArea();
		System.out.println(p.isAutomorpic(n) ? "Automorphic" : "Not Automorphic");
		
		

	}
}