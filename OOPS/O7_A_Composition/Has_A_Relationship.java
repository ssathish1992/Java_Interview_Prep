package O7_A_Composition;
class MainObject
{
	Part_Of_MainObject p1=new Part_Of_MainObject();
	public MainObject() 
	{
		System.out.println("mainobject contain this states");
	}
}

class Part_Of_MainObject
{
	public Part_Of_MainObject() 
	{
		System.out.println("Part_Of_MainObject  contains this states");
	}
}

public class Has_A_Relationship 
{
	public static void main(String [] a)
	{
		System.out.println("program starts...");
		System.out.println("object of mainobject created");
		MainObject m1= new MainObject();
		
		System.out.println("object of Part_Of_MainObject created");
		Part_Of_MainObject p1=new Part_Of_MainObject();
		System.out.println("program starts...");
	}
}
