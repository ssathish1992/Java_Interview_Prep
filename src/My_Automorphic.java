
public class My_Automorphic {

	/* 
	 user-defined static method that checks whether the number is automorphic or
	 not An automorphic number (or circular number) is a number whose square ends
	with the same digits as the number itself.
    25 Square = 625	
 
  
  //Concept:
   * 1.get number
   * 
  
	*/
	static boolean isAutomorphic(int num) {
		// determines the square of the specified number
		int square = num * num;
		// comparing the digits until the number becomes 0
		while (num > 0) 
		{
			// find the remainder (last digit) of the variable num and square and comparing
			// them
			if (num % 10 != square % 10)
				// returns false if digits are not equal
				return false;
			// reduce num and square by dividing them by 10
			num = num / 10;
			square = square / 10;
		}
		return true;
	}

	// Driver code
	public static void main(String args[]) {
		// number to be check
		// calling the method and prints the result accordingly
		System.out.println(isAutomorphic(76) ? "Automorphic" : "Not Automorphic");
		System.out.println(isAutomorphic(13) ? "Automorphic" : "Not Automorphic");
	}
}