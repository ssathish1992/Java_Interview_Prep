package O9_Type_Casting;
class parent
{
	String s1="parent variable";
	void parentMethod()
	{
		System.out.println("executing parentMethod()");
	}
}
class child extends parent
{
	String s2="child variable";
	void childMethod()
	{
		System.out.println("executing childMethod()");
	}
}
public class UPcasting
{
	public static void main(String[] args) 
	{
		System.out.println("program starts..");
		parent p1=(parent) new child();
		parent p2= new child();//->casting statement (parent) will be compiler implicitily
		System.out.println(p1.s1);
		p1.parentMethod();//-> only we can access parent properties 
		//System.out.println(p1.s2); ->not found 
		//p1.childMethod();// -> will not access the method
		System.out.println("program ends..");
	}

}
