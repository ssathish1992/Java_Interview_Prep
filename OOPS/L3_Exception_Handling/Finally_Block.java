package L3_Exception_Handling;

public class Finally_Block 
{
	public static void test2()
	{
		int n=10;
		System.out.println("entering test2()");
		try
		{
		System.out.println("result is -> "+n/0);
		}
		catch(ArithmeticException a)
		{
			System.out.println("caught ArithmeticException");
		}
		finally
		{
			System.out.println("executing finally block of test2()");
		}
		System.out.println("exiting test2()");
	}
	public static void test3()
	{
		int n=10;
		System.out.println("entering test3()");
		try
		{
		System.out.println("result is -> "+n/10);
		}
		catch(ArithmeticException a)
		{
			System.out.println("caught arthematic execption");
		}
		finally
		{
			System.out.println("executing finally block of test3()");
		}
		System.out.println("exiting test3()");
	}
	public static void main(String[] args) 
	{
		System.out.println("entering mani()");
		System.out.println("program starts...");
		test2();
		test3();
		System.out.println("program ends...");
	}
}
