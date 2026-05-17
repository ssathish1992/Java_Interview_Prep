package stringProgs;

public class ReverseString {
	public static void main(String[] args) {
		String s = "hello";
		int n = s.length();

		char[] c = s.toCharArray();
		char[] rc = new char[n];

		int temp = 0;

		for (int i = n - 1; i >= 0; i--) {
			rc[temp] = c[i];
			temp++;

		}
		
		
		System.out.println(rc);
	}
}
