package hakerRank;

import java.util.Scanner;

//scn.hasNext() - takes the value and the tell its true or false.

/*
Sample Input

Hello world
I am a file
Read me until end-of-file.
Sample Output

1 Hello world
2 I am a file
3 Read me until end-of-file.

*/







public class Prog2 {
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    
    	Scanner scn = new Scanner(System.in);
    	int i=1;
    	while(scn.hasNext()){
    	     System.out.println(i + " " + scn.nextLine());
    	       i++;
    	   }
    
    
    
    
    
    
    }
}
