package O1_Static_And_NonStatic_Members;

class Demo
{
	int a=100;
	double b=0.21;
	public void test1()
	{
		System.out.println("executing test1() in demo class");
	}
	public void test2()
	{
		System.out.println("executing test2() in demo class");
	}
}

public class O1_Non_Static_Members
{

	public static void main(String[] args)
	{
		System.out.println("Program starts");

		System.out.println("value of a is"+new Demo().a);
		System.out.println("value of b is"+new Demo().b);
		new Demo().test1();//non-static members are accessed by object with(.operator)
		
		Demo d1=new Demo();
		d1.test2();//using the refernce with (.operator)

		System.out.println("Program ends");


	}
}
