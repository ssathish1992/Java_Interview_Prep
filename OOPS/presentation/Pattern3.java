package presentation;

import java.util.Scanner;

public class Pattern3 
{
	public static void main(String[] args)
	{

	Scanner s=new Scanner(System.in);
	System.out.println("enter the size");
	int n=s.nextInt();
	
	
	for(int i=0;i<n;i++)
	{
		int k=1;		
		for(int j=0;j<=i+n-1;j++)
		{
			if(j>=n-1-i)
			{
			   if((j%2==0&&i%2==0)||(i%2==1&&j%2==1))
			     {			  	
				    System.out.print(k);
				     k++;
			     }
			     else
			     {
				     System.out.print("*");
			     }
			}
			else
			{
				System.out.print(" ");
			}
		}
		System.out.println();
	}
	}
}
