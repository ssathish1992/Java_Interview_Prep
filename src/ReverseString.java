import java.util.Iterator;
import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		System.out.println("Enter a String");

		Scanner s = new Scanner(System.in);
		String str = s.next();
		String rStr = "";
		for (int i = str.length()-1; i >= 0; i--) {

			rStr = rStr + str.charAt(i);
		}

		System.out.println(rStr);
	}

}
