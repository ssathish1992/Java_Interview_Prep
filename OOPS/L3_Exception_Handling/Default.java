package L3_Exception_Handling;
public class Default {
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
		System.out.println("result is -> "+n/0);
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
/*Exception in thread "main" java.lang.ArithmeticException: / by zero
at Exception_Handling.Default.test2(Default.java:13)-> either correct here
at Exception_Handling.Default.test1(Default.java:6)-> or here
at Exception_Handling.Default.main(Default.java:20)-> or here */
//this is stacktrace