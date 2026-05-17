//count digits in given number
package Programming_appttitude;

import java.util.Scanner;
public class A1_Count_digits 
{
	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter the number");
		int n=s.nextInt();
		int temp=n;
		int count=0;
		while(temp>0)
		{
			count++;
			temp=temp/10;
			//System.out.println("count="+count);
			//System.out.println("temp="+temp);
			
		}
		System.out.println(n+" is having "+count+" digits");

	}

	
}
/*public static void main(String[] args)
{
	int n=12345;
	int temp=n;
	int count;
	for( count=0;temp>0;count++)
	{
		System.out.println("count="+count);
		temp=temp/10;
		System.out.println("temp="+temp);
	}
	System.out.println(n+" has "+count+" digits");
}*/