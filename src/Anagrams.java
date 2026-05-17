
import java.util.Arrays;
import java.util.Scanner;

public class Anagrams {


	    public static void main(String[] args) {
	        String str1 = "can";
	        String str2 = "nca";
	        
	        if (areAnagrams(str1, str2)) {
	            System.out.println(str1 + " and " + str2 + " are anagrams.");
	        } else {
	            System.out.println(str1 + " and " + str2 + " are not anagrams.");
	        }
	    }

	    public static boolean areAnagrams(String str1, String str2) {
	        // Remove spaces and convert strings to lowercase
	        str1 = str1.replaceAll("\\s", "").toLowerCase();
	        str2 = str2.replaceAll("\\s", "").toLowerCase();
	        
	        // Check if lengths are different
	        if (str1.length() != str2.length()) {
	            return false;
	        }
	        
	        // Convert strings to character arrays
	        char[] charArray1 = str1.toCharArray();
	        char[] charArray2 = str2.toCharArray();
	        
	        // Sort the arrays
	        Arrays.sort(charArray1);
	        Arrays.sort(charArray2);
	        
	        // Compare sorted arrays
	        return Arrays.equals(charArray1, charArray2);
	    }
	}
/*
An anagram of a string is another string that contains the same characters, only the order of characters can be different. For example, “act” and “tac” are anagrams of each other. Examples: Input: str1 = “listen” str2 = “silent” Output: “Anagram”

*/