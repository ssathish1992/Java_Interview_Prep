package O4_Blocks;

public class NonStatic_Blocks22 
{
	public static void test()
	{
		System.out.println("executing test()");
	}

	static
	{//blocks will execute sequentially
		System.out.println("executing static block1");
		NonStatic_Blocks22 nsb1=new NonStatic_Blocks22();
		nsb1.test();
	}

	 {//only execute if object is created
		System.out.println("executing non_static block1");	
		test();
	 }
	
	 {
		System.out.println("executing non_static block2");	
	 }
	
	 {
		System.out.println("executing non_static block3");	
	 }
	 
	 static
		{//blocks will execute sequentially
			System.out.println("executing static block2");	
		}

	public static void main(String [] args)
	{
		System.out.println("executing main method");
		NonStatic_Blocks22 ns=new NonStatic_Blocks22();
		System.out.println("main method executed");
	}

}
