//given number is happy number or not
package Programming_appttitude;

import java.util.Scanner;
public class A5_happy_number 
{
	public static int sqdig(int n)
	{	
		int sum=0;
		while(n>0)
		{
			int r=n%10;
			sum=sum+(r*r);
			n=n/10;
			System.out.println(n);
			System.out.println(sum);
		}
		return sum;
	}

	public static void main(String [] args)
	{
		Scanner s= new Scanner(System.in);
		System.out.println("enter number");
		int n=s.nextInt();
		int temp=n;
		while(temp>9)
		{
			temp=sqdig(temp);
		}
		if(temp==1||temp==7)
		
			System.out.println(n+" is a happy number");
		else
			System.out.println(n+" is a not happy number");
	
	}
}
