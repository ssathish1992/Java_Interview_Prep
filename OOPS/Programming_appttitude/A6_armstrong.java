//
package Programming_appttitude;

import java.util.Scanner;
public class A6_armstrong 
{
	public static int power(int n)
	{
		int power=0;
		while(n>0)
		{
			power++;
			n=n/10;
		}
		return power;
	}
	public static int square(int n, int p)
	{
		int square=1;
		while(p>0)
		{
			square=square*n;
			p--;
		}
		return square;
	}
	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter number");
		int n=s.nextInt();
		int temp=n;
		int power=power(temp);
		int sum=0;
		while(temp>0)
		{
			int r=temp%10;
			sum=sum+square(r,power);
			temp=temp/10;
			//System.out.println(sum);
		}
		if(sum==n)
		{
			System.out.println(n+" is a armstrong number");
		}
		else
		{
			System.out.println(n+" is not a armstrong number");
		}	
		
	}
}
