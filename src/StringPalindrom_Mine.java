import java.io.InputStream;
import java.util.Iterator;
import java.util.Scanner;

public class StringPalindrom_Mine {

	public static void main(String[] args) {

		System.out.println("Enter the string");

		Scanner s = new Scanner(System.in);
		String s1 = s.next();
		int n = s1.length();
		char[] ca1 = s1.toCharArray();

		String s2 = "";
		int flag = 0;

		for (int i = (ca1.length) - 1; i >= 0; i--) {

			s2 = s2 + ca1[i];

		}

		System.out.println("Given String is = " + s1);
		System.out.println("Reversed String is = " + s2);

		char[] ca2 = s2.toCharArray();

		for (int i = 0; i <= ca1.length; i++) {

			if (ca1[i] == ca2[(ca2.length - i)]) {
				flag++;
			}

		}

		if (flag > 0) {
			System.out.println("Given string is a palindrom");
		} else {
			System.out.println("Given string is not a palindrom");
		}

	}
}
