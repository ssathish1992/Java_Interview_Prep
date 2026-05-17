package stringProgs;

public class DuplicateCharsInString {

	public static void main(String[] args) {
		String s = "hhh";
		char[] a = s.toCharArray();
		for (int i = 0; i < s.length(); i++) {
			for (int j = i+1; j < s.length(); j++)

			{

				if (a[i] == a[j]) {

					System.out.print(a[j]);
				}

			}

		}

	}

}
