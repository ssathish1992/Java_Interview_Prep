
import java.util.Arrays;
import java.util.Scanner;

public class FirstUniqueCharacterOfString {


	 public static void main(String[] args) {
	        String str = "lleettccoode";
	        char firstUnique = findFirstUnique(str);
	        if (firstUnique != '\0') {
	            System.out.println("First unique character in '" + str + "' is: " + firstUnique);
	        } else {
	            System.out.println("No unique character found in '" + str + "'");
	        }
	    }

	    public static char findFirstUnique(String str) {
	        // Create an array to store frequencies of characters (assuming ASCII characters)
	        int[] charCount = new int[256];

	        // Calculate frequencies of each character
	        for (int i = 0; i < str.length(); i++) {
	            charCount[str.charAt(i)]++;
	            
	            System.out.println(charCount);
	        }

	        // Find the first unique character
	        for (int i = 0; i < str.length(); i++) {
	            if (charCount[str.charAt(i)] == 1) {
	                return str.charAt(i);
	            }
	        }

	        // If no unique character found, return '\0' (null character)
	        return '\0';
	    }
	}