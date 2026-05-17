package O6_Super_And_This_statement;
class greatparent
{
	int z=1000;
	public greatparent(int a) 
	{
		//super();//->call object class constructor == CONSTRUCTOR CHAINING
		//this also call implicitily
	    System.out.println("greatparent(int a) costructor is loading the non-staic members to object");
	}
}
class parent1 extends greatparent
{
	int a=10;
	public parent1() 
	{
	    super(6);//->call the greatparent class constructor
	    //we have to write the super explicitily
	    //it will call only if you pass are because super class have only argument constructor
	    System.out.println("parent costructor is loading the non-staic members to object");
	}
}
class child1 extends parent1
{
	int b=100;
	public child1()
	{
		//super();//->call the parent class constructor->implicitily by compiler if super class
		// have default or zero arg constructor
	    System.out.println("child costructor is loading the non-staic members to object");
	}	
}
public class Super1 
{
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		greatparent g= new greatparent(6);
		System.out.println("greatparent object created");
		parent1 p=new parent1();
		System.out.println("parent object created");
		child1 c=new child1();
		System.out.println("child object created");
		System.out.println("program ends...");
	}

}
