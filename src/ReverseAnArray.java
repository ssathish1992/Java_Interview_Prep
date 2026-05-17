
import java.util.Scanner;

public class ReverseAnArray {

	    public static void main(String[] args) {
	        String sentence = "Hello World Java Program";
	        
	        // Print original sentence
	        System.out.println("Original sentence: " + sentence);
	        
	        // Reverse the order of words in the sentence
	        String reversedSentence = reverseWords(sentence);
	        
	        // Print reversed sentence
	        System.out.println("Reversed sentence: " + reversedSentence);
	    }
	    
	    // Method to reverse the order of words in a sentence
	    public static String reverseWords(String sentence) {
	        // Split the sentence into words
	        String[] words = sentence.split(" ");
	        
	        // Initialize a StringBuilder to store reversed words
	        StringBuilder reversedSentence = new StringBuilder();
	        
	        // Append words in reverse order
	        for (int i = words.length - 1; i >= 0; i--) {
	            reversedSentence.append(words[i]);
	            if (i > 0) {
	                reversedSentence.append(" "); // Add space between words
	            }
	        }
	        
	        return reversedSentence.toString();
	    }
	}
