package O6_Super_And_This_statement;

class parent
{
	int a=10;
	public parent() 
	{
	    super();//->call the object class constructor
	    System.out.println("parent costructor is loading the non-staic members to object");
	}
}
class child extends parent
{
	int b=100;
	public child()
	{
		super();//->call the parent class constructor
	    System.out.println("child costructor is loading the non-staic members to object");
	}	
}
public class Super 
{
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		parent p=new parent();
		System.out.println("parent object created");
		child c=new child();
		System.out.println("child object created");
		System.out.println("program ends...");
	}

}
