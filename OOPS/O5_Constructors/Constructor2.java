package O5_Constructors;
//anything in static will execute first before the main method
class Sample
{
	static Sample s1= new Sample();
	//Sample s2= new Sample();->loop occur stack overflow
	//if a non staic object created in class scope
	static
	{
		System.out.println("executing staic block of sample");
	}
	public Sample() 
	{
		System.out.println("executin sample constructor");
	}
}


public class Constructor2
{
	public Constructor2() 
	{
		System.out.println("executing Constructor2 constructor()");
	}
	public Constructor2(int a) 
	{
		System.out.println("executing Constructor2 constructor (int a)");
	}

	//Constructor2 c1=new Constructor2();-> only execute if object created
	//-> will give stack overflow exception because keep on executing loop will occur
	
	static Constructor2 c2=new Constructor2(6);
	
	public static void main(String[] a)
	{
		System.out.println("program starts...");
		new Constructor2();
		Sample s2=new Sample();
		System.out.println("program ends...");

	}
	
}
