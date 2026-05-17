package OO11_Polymorphism;

class parent
{
	void method()
	{
		System.out.println("original method");
	}
}
class child extends parent
{
	void method()
	{
		System.out.println("overrided method");
	}
}

public class RunTime_single {
	public static void main(String[] args)
	{
		System.out.println("program starts...");
		parent p=new child();
		p.method();
		System.out.println("called using parent object(upcasted)");
		System.out.println("program ends...");
	}

}
