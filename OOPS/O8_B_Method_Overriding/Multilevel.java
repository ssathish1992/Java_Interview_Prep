package O8_B_Method_Overriding;
class greatparent
{
	void method()
	{
		System.out.println("original method");
	}
}
class parent1 extends greatparent
{
	void method()
	{
		System.out.println("overrided method of parent1");
	}
}
class child1 extends parent
{
	void method()
	{
		System.out.println("overrided method of child1");
	}
}
public class Multilevel
{

	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		greatparent g=new greatparent();
		g.method();
		System.out.println("called using greatparent object");
		parent1 p=new parent1();
		p.method();
		System.out.println("called using parent object");
		child1 c=new child1();
		c.method();
		System.out.println("called using child object");
		System.out.println("program ends...");
	}

}
