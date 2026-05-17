package presentation;

import java.util.Scanner;

public class Pattern2
{

	public static void main(String[] args)
	{

	Scanner s=new Scanner(System.in);
	System.out.println("enter the size");
	int n=s.nextInt();
	String s1="abc";
	int sp=n/2;
	char c1 [] =s1.toCharArray();
	for(int i=0;i<n;i++)
	{
		for(int j=0;j<sp;j++)
		{
			System.out.print(" ");
		}
		for(int k=0;k<i+1;k++)
		{
			//if(k<2)
			System.out.print(c1[k]);
			//else
				//System.out.println(c1[3-k]);
		}
		if(i<n/2)
		{
			sp--;
		}
		else
		{
			sp++;
		}
		System.out.println();
	}

	}
}