package O6_Super_And_This_statement;
class Sample
{
	public Sample() 
	{
		//this("a");-> recursive constructor invocation will occur
		// cannot call calling constructor from called constructor
		//there will be super() ->call object class constructor
		System.out.println("executing Sample() constructor");
	}
	public Sample(int a) 
	{
		//no super statement is there we can write super OR this only not both
		this();
		System.out.println("executing Sample(int a) constructor");
	}
	public Sample(double b) 
	{
		this(9);//it should be in first line of constructor
		System.out.println("executing Sample(double b) constructor");
	}
	public Sample(String s) 
	{
		this(9.8);//it should be write explicitly
		System.out.println("executing Sample(String s) constructor");
	}
}
public class This 
{

	public static void main(String[] a)
	{
		System.out.println("program starts...");
		Sample s1= new Sample();
		System.out.println("object using Sample() constructor");
		System.out.println();
		
		Sample s2= new Sample(9);
		System.out.println("object using Sample(int a) constructor");
		System.out.println();
		
		Sample s3= new Sample(9.5);
		System.out.println("object using Sample(double b) constructor");
		System.out.println();
		
		Sample s4= new Sample("hi");
		System.out.println("object using Sample(String s) constructor");
		System.out.println();
		System.out.println("program ends...");
	}
}
