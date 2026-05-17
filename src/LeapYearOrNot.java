
import java.util.Scanner;

public class LeapYearOrNot {

	    public static void main(String[] args) {
	        int year = 3004; // Example year
	        
	        // Print the year and whether it is a leap year
	        System.out.println("Year: " + year);
	        if (isLeapYear(year)) {
	            System.out.println(year + " is a leap year.");
	        } else {
	            System.out.println(year + " is not a leap year.");
	        }
	    }
	    
	    // Method to check if a year is a leap year
	    public static boolean isLeapYear(int year) {
	        // Leap year logic
	        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
	            return true;
	        } else {
	            return false;
	        }
	    }
	}


