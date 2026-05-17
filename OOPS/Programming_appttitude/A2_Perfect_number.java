//write a java program to check the given number is perfect  or not
//add all factor without that number which == that number
package Programming_appttitude;

import java.util.Scanner;
public class A2_Perfect_number 
{

	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter the number");
		int n=s.nextInt();
		int sum=0;
		int i=1;
		while(i<=n/2)
		{
			if(n%i==0)
			{
				sum=sum+i;
				i++;
				//System.out.println(sum);
			}
		}
		if(sum==n)
		{
			System.out.println("The given number "+n+" is perfect number");
		}
		else
		{
		System.out.println("The given number "+n+" is not a perfect number");
		}
	}
}
