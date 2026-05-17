import java.io.InputStream;
import java.util.Iterator;
import java.util.Scanner;

public class substring {

	public static void main(String[] args) {
        String input = "abcdabcd";
        
        // Iterate through each character in the string
        for (int i = 0; i < input.length(); i++) 
        {
            char currentChar = input.charAt(i);
            
            // Check if the character is not already processed
            if (currentChar == '\0') {
                continue;
            }
            
            // Count occurrences of the current character
            int count = 1;
            for (int j = i + 1; j < input.length(); j++) {
                if (currentChar == input.charAt(j)) {
                    count++;
                    // Mark the character as processed
                    
                    System.out.println(input.substring(j + 1));
                    input = input.substring(0, j) + '\0' + input.substring(j + 1);
                    
                    System.out.println(input);
                }
            }
            
            // Print if the character repeats
            if (count > 1) {
                System.out.println(currentChar + " repeats " + count + " times.");
            }
        }
    }
}
