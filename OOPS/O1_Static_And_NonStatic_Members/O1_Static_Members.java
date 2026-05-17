package O1_Static_And_NonStatic_Members;
class Demo1
{
	static int a=100;//static data member OR class member
	static double b=0.21;
	
	public static void test1()//static function member OR static method
	{
		System.out.println("executing test1() in demo class");
	}
	public static void test2()
	{
		System.out.println("executing test2() in demo class");
	}
}

public class O1_Static_Members 
{
	public static void main(String[] args)
	{
		System.out.println("Program starts");

		System.out.println("value of a is"+Demo1.a);//class member can be called by classname with(.)
		System.out.println("value of b is"+Demo1.b);
		Demo1.test1();//method also call by classname with (.operator);
		Demo1.test2();

		System.out.println("Program ends");
	}
}
