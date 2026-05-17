package O7_B_Inheritence;
class greatparents1
{
	int z=10;
	public void greatparentMethod()
	{
		System.out.println("executing greatparentsMethod()");
	}

}
class parents extends greatparents1
{
	int a=10;
	public void parentMethod()
	{
		System.out.println("executing parentMethod()");
	}
}
class childs1 extends parents
{
	int b=100;
	public void child_1_Method()
	{
		System.out.println("executing childs-1-Method()");
	}
}
class childs2 extends parents
{
	int c=100;
	public void child_2_Method()
	{
		System.out.println("executing childs-2-Method()");
	}
}
public class Hybrid 
{
	public static void main(String[] args) 
	{
		    System.out.println("program starts...");
		   
		    greatparent1 g=new greatparent1();
			System.out.println("object of greatparent1");
	        System.out.println("z->"+g.z);
	        g.greatparentMethod();

	        parents p=new parents();
			System.out.println("object of parent");
		    System.out.println("z->"+p.z);
		    p.greatparentMethod();
			System.out.println("a->"+p.a);
			p.parentMethod();
			
			childs1 c= new childs1();
			System.out.println("object of childs1");
			System.out.println("z->"+c.z);
		    c.greatparentMethod();
			System.out.println("a->"+c.a);
			c.parentMethod();
			System.out.println("b->"+c.b);
			c.child_1_Method();
			
			childs2 c2= new childs2();
			System.out.println("object of childs2");
			System.out.println("z->"+c2.z);
		    c2.greatparentMethod();
			System.out.println("a->"+c2.a);
			c.parentMethod();
			System.out.println("b->"+c2.c);
			c2.child_2_Method();
	        System.out.println("program ends...");
	}

}
