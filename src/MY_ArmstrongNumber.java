import java.util.Arrays;
import java.util.Scanner;

public class MY_ArmstrongNumber {

	public static void main(String[] args) {

				
		/*
		 * An Armstrong number (also called a narcissistic number) is a number that equals the sum of its own digits each raised to the power of the number of digits.
		 * 
		 */
	
		System.out.println("Enter the number");
		
		Scanner s = new Scanner(System.in);
		
		int n = s.nextInt();
		int sum=n;
		int total=0;
		
		while(n>0)
		{
		 int r=n%10;
		 total = total+r*r*r;
		 n=n/10;
		}
		
		
		if (sum==total)
		{
			System.out.println("Armstrong Number");
		}else
		{
			System.out.println("Not Armstrong Number");
		}
		
	}
}