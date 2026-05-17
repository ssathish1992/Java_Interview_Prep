package L3_Exception_Handling;

public class Multiple_catch {
	public static void test()
	{
		int n=10;
		int a[] = new int[2];
		System.out.println("entering test()");
		try
		{
			System.out.println("result is -> "+n/0);//here only try stop and create object
			a[2]=3;
		}
		catch(ArithmeticException ae)//object is catche here
		{
			System.out.println("caught ArithmeticException");
		}
		catch(ArrayIndexOutOfBoundsException aiob)
		{
			System.out.println("caught ArrayIndexOutOfBoundsException");
		}
		System.out.println("exiting test()");
	}
	public static void test1()
	{
		int n=10;
		int a[] = new int[2];
		System.out.println("entering test1()");
		try
		{
			a[2]=3;
			System.out.println("result is -> "+n/0);
		}
		catch(ArithmeticException ae)
		{
			System.out.println("caught arthematic execption");
		}
		catch(ArrayIndexOutOfBoundsException aiob)
		{
			System.out.println("caught ArrayIndexOutOfBoundsException execption");
		}
		System.out.println("exiting test1()");
	}
	public static void main(String[] args) 
	{
		System.out.println("entering main()");
		System.out.println("program starts...");
		test();
		test1();
		System.out.println("program ends...");
	}

}
