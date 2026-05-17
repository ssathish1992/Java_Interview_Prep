package BS2_Operators;
public class IncrementAndDecrement2 
{
	public static void main(String[] args)
	{
		int i=1;
		int j=1;
		int z;
		int x=2;
		int y=2;
		System.out.println("===================================");
		System.out.println("value of i before increment is "+i);
		
		z=++i +1;		System.out.println("pre increment");
		
		System.out.println("value of z is "+z);
		System.out.println("value of i after increment is "+i);
		System.out.println("===================================");
		
		
		System.out.println("value of j before increment is "+j);
		
		z=j++ +1;		System.out.println("post increment");
		
		System.out.println("value of z is "+z);
		System.out.println("value of i after increment is "+j);
		System.out.println("===================================");
		
		System.out.println("value of x before decrement is "+x);
		
		z=--x +1;		System.out.println("pre decrement");
		
		System.out.println("value of z is "+z);
		System.out.println("value of x after decrement is "+x);
		System.out.println("===================================");
		
		System.out.println("value of y before decrement is "+y);
		
		z=y-- +1;		System.out.println("post decrement");
		
		System.out.println("value of z is "+z);
		System.out.println("value of i after decrement is "+i);
		System.out.println("===================================");
	
	}
}
