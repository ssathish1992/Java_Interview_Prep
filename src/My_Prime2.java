import java.util.Iterator;

public class My_Prime2 {

	public static void main(String[] args) {

		int limit = 20;

		int count = 0;

		for (int i = 1; i <= limit; i++) {
			count = 0;
			for (int j = 2; j < i / 2; j++) {

				if (i % j == 0) {

					count++;
					break;
				}

			}
			if (count == 0) {
				System.out.println(i);
			}

		}

	}
}