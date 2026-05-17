package presentation;
import java.util.Scanner;

public class Zpattern 
{

	public static void main(String []args)
	{
		int n=20;
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				
					if(j==0||(i+j==n/2+1&&i<=n/2)||(i-n/2+1==j&&i>n/2))
					{
						System.out.print("*");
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
