package TechMock;
import java.util.Scanner;

public class Pattern8c 
{

	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size");
		int n=s.nextInt();
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n/2;j++)
			{
				
				if(i==0||j==0||j==n/2||i==n/2||(j==n/2-1&&i<n/2))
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
