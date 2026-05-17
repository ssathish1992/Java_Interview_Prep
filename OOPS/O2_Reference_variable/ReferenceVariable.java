package O2_Reference_variable;

class Demo2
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
public class ReferenceVariable 
{

	public static void main(String[] args)
	{
		System.out.println("Program starts");

		Demo2 ref1=new Demo2();
		System.out.println("value of a is"+ref1.a);
		System.out.println("value of b is"+ref1.b);
		
		ref1.test1();
		ref1.test2();

		System.out.println("Program ends");


	}

}

