
public class My_Polyndrom {

	public static void main(String[] args) {

		String s = "madam";

		String s2 = "";
		char[] cArr = s.toCharArray();

		for (int i = cArr.length - 1; i >= 0; i--) {

			System.out.println(cArr[i]);
			s2 = s2 + cArr[i];

		}

		
		System.out.println(s2);
		if (s.contains(s2)) {

			System.out.println("Polyndrom");

		} else {
			System.out.println("NotPolyndrom");
		}

	}
}
