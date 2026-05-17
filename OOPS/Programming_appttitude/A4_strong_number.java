// entered number is strong or not
//sum of all individual didits factorial is equal to that number
//145-> 1!+4!+5! should equal 145
package Programming_appttitude;

import java.util.Scanner;
public class A4_strong_number 
{
	public static void main(String [] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter a number");
		int n=s.nextInt();
		int temp=n;
		int sum=0;
		while(temp>0)
		{
	         sum=sum+factorial(temp%10);
	         temp=temp/10;
		}
		if(sum==n)
		{
			System.out.println("it is a strong number");
		}
		else
		{
			System.out.println("it is not a strong number");	
		}
	}
	static int factorial(int n)
	{
		int f=1;
		while(n>1)
		{
			f=f*n;
			n--;
		}return f;
	}
}
