package stringProgs;

import java.util.Iterator;

public class CountTheCharsInString {

	public static void main(String[] args) {
		String s = "123456789";

		int n = s.length();
		int count = 0;

		for (int i = 0; i < n; i++) {

			if (s.charAt(i) != ' ') {

				count++;

			}
		}

		System.out.println("Total Number of Chars in given string is = " + count);
	}

}


/*
Algorithm
STEP 1: START
STEP 2: DEFINE String string = "The best of both worlds".
STEP 3: SET count =0.
STEP 4: SET i=0. REPEAT STEP 5 to STEP 6 UNTIL i<string.length
STEP 5: IF (string.charAt(i)!= ' ') then count =count +1.
STEP 6: i=i+1
STEP 7: PRINT count.
STEP 8: END
Program:
public class CountCharacter    
{    
    public static void main(String[] args) {    
        String string = "The best of both worlds";    
        int count = 0;    
            
        //Counts each character except space    
        for(int i = 0; i < string.length(); i++) {    
            if(string.charAt(i) != ' ')    
                count++;    
        }    
            
        //Displays the total number of characters present in the given string    
        System.out.println("Total number of characters in a string: " + count);    
    }    
}

*/