package TechMock;
import java.util.Scanner;

public class Pattern8A 
{

	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size");
		int n=s.nextInt();
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				if(i>=n/2&&i<n)
				{
					if(j==0||j==n-1)
					{
						System.out.print("*");
					}
					else if(i==j||(i+j==n-1))
							{
						      System.out.print("*");
							}
					else
					{
						System.out.print(" ");
					}
				}
				else if(j==0||j==n-1)
				{
					System.out.print("*");
				}
				else
				{
					System.out.print(" ");
				}
			}System.out.println();
		}
	}
}
