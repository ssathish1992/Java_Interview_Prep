package TechMock;
import java.util.Scanner;

public class Question6 
{

	public static int [] half(int a[])
	{
		int a1[]=new int[a.length];
		//System.out.println(a.length);
		int j=0;
		
		for(int i=0;i<a.length;i++)
		{
			if(i<a.length/2)
			{
			a1[i]=a[a.length/2-1+1+i];
			}
			else
			{
				a1[i]=a[a.length-1-i];
			}
			//j++;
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
		a1=half(a);
		for(int i=0;i<a1.length;i++)
		{
			System.out.print(a1[i]);
		}

		
		
	}

}
