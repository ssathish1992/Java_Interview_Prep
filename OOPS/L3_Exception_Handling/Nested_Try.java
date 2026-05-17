package L3_Exception_Handling;

public class Nested_Try {
	public static void test()
	{
		int n=10;
		int a[] = new int[2];
		System.out.println("entering test()");
		try
		{
			try
			{
				a[2]=3;
			}
			catch(ArrayIndexOutOfBoundsException aiob)
			{
				System.out.println("caught ArrayIndexOutOfBoundsException");
			}
			System.out.println("result is -> "+n/0);//here only try stop and create object
		}
		catch(ArithmeticException ae)//object is catche here
		{
			System.out.println("caught ArithmeticException");
		}
		
		System.out.println("exiting test()");
	}
	public static void main(String[] args) 
	{
		System.out.println("entering main()");
		System.out.println("program starts...");
		test();
		System.out.println("program ends...");
	}

}
