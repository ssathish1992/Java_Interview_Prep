package techApti;


public class StringReverse {

	public static void main(String[] args) {

		String s = "hello";

		int temp = 0;

		char[] c = s.toCharArray();

		int l = c.length;

		char[] newc = new char[l];

		for (int i = l - 1; i >= 0; i--) {
			newc[temp] = c[i];
			temp++;
		}

		System.out.println(newc);
	}

}
