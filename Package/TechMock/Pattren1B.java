package TechMock;
import java.util.Scanner;

public class Pattren1B 
{

	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size");
		int n=s.nextInt();
		int star=1;
		int space=n/2;
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<space;j++)
			{
				System.out.print(" " );
			}
			for(int k=0;k<star;k++)
			{
				System.out.print("*");
			}
			if(i<n/2)
			{
				star=star+2;
				space--;
			}
			else
			{
				star=star-2;
				space++;
			}
			System.out.println();
		}
	}
}
