package O8_B_Method_Overriding;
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
public class Single 
{
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		parent p=new parent();
		p.method();
		System.out.println("called using parent object");
		child c=new child();
		c.method();
		System.out.println("called using child object");
		System.out.println("program ends...");
	}

}
