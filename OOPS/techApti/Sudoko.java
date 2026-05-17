package techApti;

import java.util.Scanner;
public class Sudoko 
{
	static Scanner s=new Scanner(System.in);
	public static void dispmat(int c[][])
	{		
		for(int i=0;i<c.length;i++)
		{
			for(int j=0;j<c.length;j++)
			{
				System.out.print("  "+c[i][j]);				
			}System.out.println();
		}
	}

	public static void checkSudoko(int a[][])
	{
		boolean sdko=true;
		int sum=0;
		for(int i=0;i<9;i++)
		{
			 sum=0;
			for(int j=0;j<9;j++)
			{
				sum=sum+a[i][j];
			}
			if(sum!=45)
			{
				sdko=false;
			}
		}
		for(int j=0;j<9;j++)
		{
			 sum=0;
			for(int i=0;i<9;i++)
			{
				sum=sum+a[i][j];
			}
			if(sum!=45)
			{
				sdko=false;
			}
		}
		for(int x=0;x<9;x=x+3)
		{
			 sum=0;
			for(int i=0+x;i<3+x;i++)    //1st sqre
			{
				for(int j=0;j<3;j++)
				{
					sum=sum+a[i][j];
				}			
			}
			if(sum!=45)
			{
				sdko=false;
			} 
			
			sum=0;
			for(int i=0+x;i<3+x;i++)    //2nd sqre
			{
				for(int j=3;j<6;j++)
				{
					sum=sum+a[i][j];
				}			
			}
			if(sum!=45)
			{
				sdko=false;
			}
			    
			    sum=0;
				for(int i=0+x;i<3+x;i++)    //3rd sqre
				{
					for(int j=0;j<3;j++)
					{
						sum=sum+a[i][j];
					}			
				}
				if(sum!=45)
				{
					sdko=false;
				}
		}
		if(sdko==true)
			System.out.println("valid");
		else
			System.out.println("invalid");
	}
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter order");
		System.out.println("m==");
		int m=s.nextInt();
		System.out.println("n==");
		int n=s.nextInt();
		int [][] a=new int[m][n];
		System.out.println("matrix 1");
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				a[i][j]=s.nextInt();
			}
		}
		dispmat(a);
		checkSudoko(a);
		
	}

}
