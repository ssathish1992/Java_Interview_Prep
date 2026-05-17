package O7_B_Inheritence;

class parent
{
	 int a=10;
	public void parentMethod()
	{
		System.out.println("executing parentMethod()");
	}
}
class child extends parent
{
	int b=100;
	public void childMethod()
	{
		System.out.println("executing childMethod()");
	}
}
public class Single {

	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		
		parent p=new parent();
		System.out.println("object of parent");
		System.out.println("a->"+p.a);
		p.parentMethod();
		
		child c= new child();
		System.out.println("object of child");
		System.out.println("a->"+c.a);
		c.parentMethod();
		System.out.println("b->"+c.b);
		c.childMethod();
		
		System.out.println("program ends...");
	}

}
