package TechMock;
import java.util.Scanner;

public class Question7 
{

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
		System.out.println("matrix 2");
		int [][] b=new int[m][n];
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				b[i][j]=s.nextInt();
			}
		}
		int [][]sum=new int[m][n];
		System.out.println("added matrix 1&2 is");
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				sum[i][j]=a[i][j]+b[i][j];
			}
		}
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				System.out.print(sum[i][j]+" ");
			}
			System.out.println();
		}

		
	}
}
