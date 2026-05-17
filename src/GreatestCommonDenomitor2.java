import java.io.InputStream;
import java.util.Iterator;
import java.util.Scanner;



	public class GreatestCommonDenomitor2 {
		// Method to calculate GCD iteratively
	    public static int findGCD(int a, int b) {
	        while (b != 0) {
	            int temp = b;
	            b = a % b;
	            a = temp;
	        }
	        return a;
	    }
	    
	    public static void main(String[] args) {
	        int num1 = 10;
	        int num2 = 20;
	        
	        // Calculate GCD
	        int gcd = findGCD(num1, num2);
	        
	        // Print the GCD
	        System.out.println("GCD of " + num1 + " and " + num2 + " is: " + gcd);
	    }
	
}