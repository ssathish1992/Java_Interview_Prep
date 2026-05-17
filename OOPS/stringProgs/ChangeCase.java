package stringProgs;

public class ChangeCase {

	public static void main(String[] args) {
		String s = "aHaH";
		
		
		char[] a = s.toCharArray();

		for (int i = 0; i < s.length(); i++) {

			if (s.charAt(i) >= 'a' & s.charAt(i) <= 'z') {

				a.toString().toUpperCase();
				System.out.println(a[i]);

			} else {

				a.toString().toLowerCase();
				System.out.println(a[i]);

			}

		}

	}

}


/*

String s1 = "aHaH";
System.out.println(s1.toLowerCase());
System.out.println(s1.toUpperCase());
*/