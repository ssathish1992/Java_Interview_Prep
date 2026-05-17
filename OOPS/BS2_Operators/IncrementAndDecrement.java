package BS2_Operators;

public class IncrementAndDecrement 
{

	public static void main(String [] args)
	{
		int a=10;
		int b=20;
		System.out.println("increment");
		System.out.println(a);
		System.out.println("post increment");
		System.out.println("a++ -> "+a++);
		System.out.println(a);
		
		System.out.println(b);
		System.out.println("pre increment");
		System.out.println("++b -> "+(++b));
		System.out.println(b);
		
		System.out.println("dcrement");
		System.out.println(a);
		System.out.println("post decrement");
		System.out.println("a-- -> "+a--);
		System.out.println(a);
		
		System.out.println(b);
		System.out.println("pre decrement");
		System.out.println("--b -> "+(--b));
		System.out.println(b);


	}
}
