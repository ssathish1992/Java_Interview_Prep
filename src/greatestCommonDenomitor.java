import java.io.InputStream;
import java.util.Iterator;
import java.util.Scanner;



	public class greatestCommonDenomitor {
	    // Method to calculate GCD using Euclidean algorithm
	    public static int findGCD(int a, int b) {
	        // Make sure a >= b
	        if (b == 0) {
	            return a; // GCD is found when b is 0
	        }
	        // Recursively find GCD
	        return findGCD(b, a % b);
	        
	        // % - gives the reminder as output
	    }
	    
	    public static void main(String[] args) {
	        int num1 = 24;
	        int num2 = 36;
	        
	        // Calculate GCD
	        int gcd = findGCD(num1, num2);
	        
	        // Print the GCD
	        System.out.println("GCD of " + num1 + " and " + num2 + " is: " + gcd);
	    }
	
}