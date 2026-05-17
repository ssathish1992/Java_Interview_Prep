package TechMock;
import java.util.Scanner;

public class Question2 
{
	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter the number");
		int n=s.nextInt();
		int sum=0;
		int t=n;
		int i=1;
		while(i<n/2)
		{
			if(n%i==0)
			{
				sum=sum+i;
				
				//System.out.println(sum);
			}i++;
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
