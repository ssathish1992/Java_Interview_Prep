package ExecutionMock;
import java.util.Scanner;

public class Array_sum_of_evenANDodd 
{
	public static void main(String[] args)
	{ 
		Scanner s= new Scanner(System.in);
		System.out.println("enter the number of elements");
		int size=s.nextInt();
		int a[]= new int[size];
		System.out.println("enter array elements ");
		for (int i = 0; i < a.length; i++) 
		{
			a[i]=s.nextInt();
		}
		System.out.println("given array contains");
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
		int esum=0;
		int osum=0;
		for (int i = 0; i < a.length; i++) 
		{
			if(a[i]%2==0)
			{
				esum=esum+a[i];
			}
			else
			{
				osum=osum+a[i];
			}
		}
		System.out.println("sum of even numbers in array -> "+esum);
		System.out.println("sum of odd numbers in array -> "+osum);
	}
}
