package L3_Exception_Handling;

public class Throw {

	public static void test(int i, int j) 
	{
		System.out.println("entering test()");
		try
		{
		throw new ArithmeticException();
		}
		catch(Exception a)
		{
			System.out.println("caught exception");
		}
		System.out.println("exiting test()"); //->unreachable code comp time error
	}
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		test(0,0);
		System.out.println("program ends...");	
	}

}
