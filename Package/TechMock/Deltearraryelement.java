package TechMock;
import java.util.Scanner;

public class Deltearraryelement 
{

	public static void disparry(int a1[])
	{
		for(int i=0;i<a1.length;i++)
		{
			System.out.print(a1[i]);
			System.out.print(" ");
		}
		System.out.println("");
	}
	public static int [] delarry(int n,int[] a)
	{
		System.out.println("method delarry is executing");
		int a1[]=new int[a.length-1];
		for(int i=0;i<a.length-1;i++)
		{
			if(i<n)
			{
				a1[i]=a[i];
			}
			if(i>=n)
			{
			     a1[i]=a[i+1];
			}
		}return a1;
	}
	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size of array");
		int n=s.nextInt();
		int a[] = new int[n];
		for(int i=0;i<n;i++)
		{
			a[i]=s.nextInt();
		}
		System.out.println("enter the index of array to delete");
		int index=s.nextInt();
		int [] a1=delarry(index,a);
		System.out.println("deleted array after deleting "+a[index]+" is");
		disparry(a1);
		System.out.println("do you want to delete again");
		String s1=s.next();
		if(s1.equalsIgnoreCase("yes"))
		{
			System.out.println("enter the index of array to delete");
			index=s.nextInt();
			int[] a2=delarry(index,a1);
			System.out.println("deleted array after deleting "+a1[index]+" is");
			disparry(a2);
		}
	}
}
