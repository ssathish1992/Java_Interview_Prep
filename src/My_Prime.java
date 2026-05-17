import java.util.Iterator;

public class My_Prime {
	public static void main(String[] args) {
		int n = 13;

		if (n == 1 || n == 2) {
			System.out.println("Given nummber is prime");

		}

		int flag = 0;

		for (int i = 2; i < n / 2; i++) {

			if (n % i == 0) {
				flag++;
				break;
			}

		}

		if (flag > 0) {
			System.out.println("NOT PRIME");
		} else {
			System.out.println(" PRIME");
		}

	}
}
