package presentation;

import java.util.Scanner;

public class Pattern1 
{

	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size");
		int n=s.nextInt();
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<1+i;j++)
			{
				if(j%2==0)
				{
					System.out.print("1");
				}
				else
				{
					System.out.print("0");
				}
			}System.out.println();
		}
	}
}
