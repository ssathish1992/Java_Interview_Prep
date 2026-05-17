package L3_Exception_Handling;

import java.util.Scanner;

public class Throws {
	public void test(int i,int j) throws Exception
	{
		System.out.println("entering test()");
		int a[] = new int [3];
		a[i]=2;
		System.out.println("a[i] -> "+a[i]);
		int c=10/j;
		System.out.println("c -> "+c);
		System.out.println("exiting test()");
	}
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		Throws t1= new Throws();
		Scanner s= new Scanner(System.in);
		System.out.println("enter i & j");
		int i=s.nextInt();
		int j=s.nextInt();
		try
		{
			t1.test(i, j);
		} catch (Exception e) 
		{
			e.printStackTrace();
		}
		System.out.println("program ends...");
	}

}
