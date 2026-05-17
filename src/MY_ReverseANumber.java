import java.util.Iterator;

public class MY_ReverseANumber {

	public static void main(String[] args) {

		int n = 1243;

		int revN = 0;

		while (n != 0) {

			int r = n % 10;

			revN = revN * 10 + r;

			System.out.println(revN);
			n = n / 10;

		}

		System.out.println(revN);

	}
}
