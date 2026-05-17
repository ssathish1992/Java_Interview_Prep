package Assignment;
import javax.swing.SortingFocusTraversalPolicy;

public class Array_display 
{

	public static void main(String[] args)
	{
		int[] a=new int[7];
		a[0]=1;
		a[1]=2;
		a[2]=3;
		a[3]=4;
		a[4]=5;
		a[5]=6;
		a[6]=7;
		int size=a.length;
		System.out.println("size is "+size);
		System.out.println("first value is "+a[size-size]);
		System.out.println("middle value is "+a[size/2]);
		System.out.println("last value is "+a[size-1]);
		
		
		
		
	}
}
