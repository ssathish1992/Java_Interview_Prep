
import java.util.Scanner;

public class july14_reverseAwordsInSentence {

	    public static void main(String[] args) {
	        int[] arr = {21, 31, 41, 45, 51,24};
	        
	        // Print original array
	        System.out.print("Original array: ");
	        printArray(arr);
	        
	        // Reverse the array in place
	        reverseArray(arr);
	        
	        // Print reversed array
	        System.out.print("Reversed array: ");
	        printArray(arr);
	    }
	    
	    // Method to reverse the array in place
	    public static void reverseArray(int[] arr) {
	        int length = arr.length;
	        for (int i = 0; i < length / 2; i++) {
	            int temp = arr[i];
	            arr[i] = arr[length - 1 - i];
	            arr[length - 1 - i] = temp;
	        }
	    }
	    
	    // Method to print the elements of an array
	    public static void printArray(int[] arr) {
	        for (int i = 0; i < arr.length; i++) {
	            System.out.print(arr[i] + " ");
	        }
	        System.out.println();
	    }
	}

