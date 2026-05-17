package L3_Exception_Handling;

public class Generic {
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
			catch(Exception e)//we dont know what is the exact exception
			{
				System.out.println("caught Exception");
				e.printStackTrace();
			}
			System.out.println("result is -> "+n/0);//here only try stop and create object
		}
		catch(Exception e)//any excetion occured it is catched
		{
			System.out.println("caught Exception");
			e.printStackTrace();//using this we can know the type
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
