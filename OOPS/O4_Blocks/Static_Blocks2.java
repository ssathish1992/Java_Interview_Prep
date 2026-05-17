package O4_Blocks;

public class Static_Blocks2 
{
	static int a;
	static
	{
		a=10;//blocks are used to intialise the static members
		System.out.println("executing static block1");	
	}
	static
	{
		a=20;//we can reinitialise the variable
		System.out.println("executing static block2");	
		Static_Blocks2.test();
	}
	static
	{//blocks will execute sequentially
		System.out.println("executing static block3");	
	}
	public static void test()
	{
		System.out.println("executing test()");
	}
	public static void main(String [] args)
	{
		System.out.println("executing main method");
		System.out.println(a);
		System.out.println("main method executed");
	}
}
