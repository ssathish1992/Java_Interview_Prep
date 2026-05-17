package MockJava;
import java.util.Scanner;

public class reverseRow 
{

	public static int [][] reverse(int a[][])
	{
		int c[][]=new int[a.length][a.length];
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a.length/2;j++)
			{
				if(j<a.length)
			    c[i][j] =a[i][j];
				a[i][j]=a[i][a.length-j-1];
				a[i][a.length-1-j]=c[i][j];
			}
		}
		return c;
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
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				System.out.print(a[i][j]+" ");
			}System.out.println();
		}
		reverse(a);
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				System.out.print(a[i][j]+" ");
			}System.out.println();
		}


		
	}
}
