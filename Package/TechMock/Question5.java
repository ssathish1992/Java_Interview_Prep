package TechMock;
import java.util.Scanner;

public class Question5 
{
	public static int [] reverse(int a[])
	{
		int a1[]=new int[a.length];
		//System.out.println(a.length);
		
		for(int i=0;i<a.length;i++)
		{
			a1[i]=a[a.length-1-i];
			//System.out.print(a1[i]);
		}
		
		return a1;
		
	}

	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter the number");
		int n=s.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++)
		{
			a[i]=s.nextInt();
		}
		int a1[]=new int[n];
		a1=reverse(a);
		for(int i=0;i<a1.length;i++)
		{
			System.out.print(a1[i]);
		}

		
		
	}
}
