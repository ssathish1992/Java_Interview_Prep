package O7_B_Inheritence;

class greatparent1
{
	int z=10;
	public void greatparentMethod()
	{
		System.out.println("executing greatparentMethod()");
	}

}
class parent1 extends greatparent1
{
	int a=10;
	public void parentMethod()
	{
		System.out.println("executing parentMethod()");
	}
}
class child1 extends parent1
{
	int b=100;
	public void childMethod()
	{
		System.out.println("executing childMethod()");
	}
}

public class Multilevel
{
	public static void main(String[] args) 
	{
        System.out.println("program starts...");
        
        greatparent1 g=new greatparent1();
		System.out.println("object of greatparent1");
        System.out.println("z->"+g.z);
        g.greatparentMethod();
		
		parent1 p=new parent1();
		System.out.println("object of parent1");
		System.out.println("z->"+p.z);
	    p.greatparentMethod();
		System.out.println("a->"+p.a);
		p.parentMethod();
		
		child1 c= new child1();
		System.out.println("object of child1");
		System.out.println("z->"+c.z);
	    c.greatparentMethod();
		System.out.println("a->"+c.a);
		c.parentMethod();
		System.out.println("b->"+c.b);
		c.childMethod();
		
		System.out.println("program ends...");		
	}
}
