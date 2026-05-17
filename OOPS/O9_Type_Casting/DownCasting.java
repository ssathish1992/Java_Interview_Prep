package O9_Type_Casting;
class parent1
{
	String s1="parent variable";
	void parentMethod()
	{
		System.out.println("executing parentMethod()");
	}
}
class child1 extends parent1
{
	String s2="child variable";
	void childMethod()
	{
		System.out.println("executing childMethod()");
	}
}
public class DownCasting 
{
	public static void main(String[] args) 
	{
		System.out.println("program starts..");
		parent1 p1=new child1();
		System.out.println(p1.s1);
		p1.parentMethod();//-> only we can access parent properties 
		//System.out.println(p1.s2); ->not found 
		//p1.childMethod();// -> will not access the method
		
		//child1 c1= (child) new parent1();// cannot covert(downcast) until it upcasted
		child1 c2=(child1)p1;
		c2.parentMethod();
		c2.childMethod();
		System.out.println(c2.s1);
		System.out.println(c2.s2);
		
		System.out.println("string representation-> "+p1);//same object
		System.out.println("string representation-> "+c2);//only one object created
		System.out.println("hashcode of p1-> "+p1.hashCode());
		System.out.println("hashcode of p1-> "+c2.hashCode());
		System.out.println("program ends..");
	}

}
