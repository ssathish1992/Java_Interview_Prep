package ExecutionMock;
import java.util.Scanner;

public class Array_duplicates_remove {
	public static int[] dup(int a[])
	{
		int size=a.length;
		for (int i = 0; i < size; i++) 
		{
			for (int j = i+1; j < size; j++) 
			{
				if(a[i]==a[j])
				{
					while(j<size-1)
					{
						a[j]=a[j+1];
						j++;
					}
					size--;
					i--;
				}
			}
		}
		System.out.println("size -> "+size);
		int ar[]= new int[size];
		for (int i = 0; i < ar.length; i++) 
		{
			ar[i]=a[i];
		}
		return ar;
	}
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
		a=dup(a);
		System.out.println("new array contains");
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}

	}

}
