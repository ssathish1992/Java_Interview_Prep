package O9_Type_Casting;

class greatparents1
{
	public void greatparentMethod()
	{
		System.out.println("executing greatparentMethod()");
	}

}
class parents1 extends greatparents1
{
	public void parentMethod()
	{
		System.out.println("executing parentMethod()");
	}
}
class childs1 extends parents1
{
	public void childMethod()
	{
		System.out.println("executing childMethod()");
	}
}
public class Multilevel_Upcasting 
{
	public static void main(String[] args)
	{

		greatparents1 g1= new childs1();
		g1.greatparentMethod();
		
		parents1 p1= new childs1();
		p1.greatparentMethod();
		p1.parentMethod();
		
		//****DOWNCASTING***********
		childs1 c1= (childs1) g1;
		c1.greatparentMethod();
		c1.parentMethod();
		c1.childMethod();
	}

}
