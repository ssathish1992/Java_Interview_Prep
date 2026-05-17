package L3_Exception_Handling;

public class Custom {
	public static void test1()
	{
		System.out.println("entering test1()");
		test2();
		System.out.println("exiting test1()");
	}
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
			System.out.println("caught arthematic execption");
		}
		System.out.println("exiting test2()");
	}
	public static void main(String[] args) 
	{
		System.out.println("entering mani()");
		System.out.println("program starts...");
		test1();
		System.out.println("program ends...");
	}
}
