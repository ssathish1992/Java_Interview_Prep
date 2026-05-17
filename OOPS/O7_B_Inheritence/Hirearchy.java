package O7_B_Inheritence;
class parentt
{
	int a=10;
	public void parentMethod()
	{
		System.out.println("executing parentMethod()");
	}
}
class childd1 extends parentt
{
	int b=100;
	public void child_1_Method()
	{
		System.out.println("executing childMethod()");
	}
}
class childd2 extends parentt
{
	int c=100;
	public void child_2_Method()
	{
		System.out.println("executing childMethod()");
	}
}
public class Hirearchy 
{
	public static void main(String[] args) 
	{
        System.out.println("program starts...");
        parentt p=new parentt();
		System.out.println("object of parent");
		System.out.println("a->"+p.a);
		p.parentMethod();
		
		childd1 c= new childd1();
		System.out.println("object of child1");
		System.out.println("a->"+c.a);
		c.parentMethod();
		System.out.println("b->"+c.b);
		c.child_1_Method();
		
		childd2 c2= new childd2();
		System.out.println("object of child2");
		System.out.println("a->"+c2.a);
		c.parentMethod();
		System.out.println("b->"+c2.c);
		c2.child_2_Method();
        System.out.println("program ends...");

	}
}
