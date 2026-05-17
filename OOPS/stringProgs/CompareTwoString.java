package stringProgs;

public class CompareTwoString {

	public static void main(String[] args) {

		String s1 = "sample";

		String s2 = "sample";

		boolean flag = true;

		char[] c1 = s1.toCharArray();
		char[] c2 = s2.toCharArray();

		for (int i = 0; i < c2.length; i++) {
			if (c1[i] != c2[i]) {
				System.out.println("Given Strings are not Equal");
				flag = false;
				break;

			}

		}

		if (flag) {
			System.out.println("Given Strings are Equal");
		}

	}

}
