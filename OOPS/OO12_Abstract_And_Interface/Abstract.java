package OO12_Abstract_And_Interface;

abstract class demo
{
	abstract public void abstract_method();//only declaration
	public static void mathod2()//abstract class can have concrete method also
	{
		System.out.println("executing method2 in demo");
	}
	public void mathod3()
	{
		System.out.println("executing method3 in demo");
	}
	public demo() 
	{
		super();
	}
	
}
class sample extends demo
{
	@Override
	public void abstract_method() //should override
	{
		System.out.println("executing abstract method");	
	}
	
}
public class Abstract {
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		demo d1= new sample();
		d1.abstract_method();
		d1.mathod3();
		d1.mathod2();//static method can also call by object reference
		demo.mathod2();
		System.out.println("program ends...");
	}

}
