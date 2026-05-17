package TechMock;
import java.util.Scanner;

public class AAA 
{
	public static void dispmat(int c[][])
	{		
		for(int i=0;i<c.length;i++)
		{
			for(int j=0;j<c.length;j++)
			{
				System.out.print(" | "+c[i][j]+" | ");				
			}System.out.println();
		}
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
	}
}
