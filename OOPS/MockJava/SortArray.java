package MockJava;
import java.util.Scanner;

public class SortArray {
	public static int[][] sort(int a[][])
	{
		int c[][]=new int[a.length][a.length];
		
		for(int i=0;i<a.length;i++)
		{
			for(int j=0, k=j+1;j<a.length&&k<a.length;j++)
			{
				if(a[i][j]>a[i][k])
				{
			    c[i][j] =a[i][j];
				a[i][j]=a[i][k];
				a[i][k]=c[i][j];
				}
				else
				{
					c[i][j]=a[i][j];
				}
				
			}
		}
		for(int j=0;j<c.length;j++)
		{
			for(int i=0,k=i+1;i<a.length&&k<a.length;i++)
			{
				if(a[i][j]>a[k][j])
				{
			    c[i][j] =a[i][j];
				a[i][j]=a[k][j];
				a[k][j]=c[i][j];
				}
				else
				{
					c[i][j]=a[i][j];
				}
	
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
			sort(a);
			for(int i=0;i<m;i++)
			{
				for(int j=0;j<n;j++)
				{
					System.out.print(a[i][j]+" ");
				}System.out.println();
			}

	}

}
