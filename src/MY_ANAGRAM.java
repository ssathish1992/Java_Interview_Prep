import java.util.Arrays;
import java.util.Scanner;

public class MY_ANAGRAM {

	public static void main(String[] args) {
		/*	Concept
		1. Get 2 srings
		2. Convert each string to char array
		3. Compare both array
	what is anagram
	An anagram is a word or phrase formed by rearranging the letters of a different word or phrase, typically using all the original letters exactly once.

Examples:
"listen" → "silent"
"astronomer" → "moon starer"
"debit card" → "bad credit"	

*/
		
		System.out.println("Enter first string");

		Scanner s = new Scanner(System.in);

		String str1 = s.next();

		System.out.println("Enter second string");
		String str2 = s.next();
		
		
		char[] charArr1 = str1.toCharArray();
		Arrays.sort(charArr1);
		
		char[] charArr2 = str2.toCharArray();
		Arrays.sort(charArr2);
		
		
	 if(Arrays.equals(charArr1, charArr2))
	 {
		 System.out.println("Given words "+str1+"and "+str2+ "are an anagram");
		 
	 }else
	 {
		 System.out.println("Given words "+str1+" and "+str2+" are not an anagram");
	 }
		
	}

}
