
public class FindVowels {
	public static void main(String[] args) {

		String s = "hi";

		char[] a = s.toCharArray();

		int count = 0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] == 'a' || a[i] == 'e' || a[i] == 'i' || a[i] == 'o' || a[i] == 'u')

			{

				count++;
				System.out.println(a[i]);
			}

		}

		if (count > 0) {

		}

	}
}
