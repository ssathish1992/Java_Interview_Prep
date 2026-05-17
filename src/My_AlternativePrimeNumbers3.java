import java.lang.Math;
public class My_AlternativePrimeNumbers3 {

	    public static void main(String[] args) {
	        int limit = 50; // Change this to your desired limit
	        int counter = 0; // To track alternate primes
	        
	        System.out.println("Alternate Prime Numbers up to " + limit + ":");
	        
	        for (int num = 2; num <= limit; num++) {
	            if (isPrime(num)) {
	                counter++;
	                // Print only if counter is odd (1st, 3rd, 5th... prime)
	                if (counter % 2 != 0) {
	                    System.out.print(num + " ");
	                }
	            }
	        }
	    }
	    
	    // Method to check if a number is prime
	    public static boolean isPrime(int num) 
	    {
	        if (num <= 1) 
	        {
	            return false;
	        }
	        for (int i = 2; i <= num/2; i++) 
	        {
	            if (num % i == 0) 
	            {
	                return false;
	            }
	        }
	        return true;
	    }
	}