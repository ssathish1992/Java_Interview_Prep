package O4_Blocks;

public class NonStatic_Blocks2 
{
	static int a;
	int b;	
	{//only execute object is created
		b=10;
		System.out.println("executing non_static block1");	
	}
	
	{
		a=20;//we can initialise also static member also in nonstatic block
		System.out.println("executing non_static block2");	
	}
	
	{
		System.out.println("executing non_static block3");	
	}
	public static void main(String [] args)
	{
		System.out.println("executing main method");
		System.out.println("a-> "+a);//before execution of block it will not initialized
		NonStatic_Blocks2 nsb=new NonStatic_Blocks2();
		System.out.println("b-> "+nsb.b);
		System.out.println("a-> "+a);
		System.out.println("main method executed");
	}
}
