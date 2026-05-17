package O8_A_Method_Overloading;
//*************we can acheive compile time polymorphism***********************
class Addition
{
	public void add(int a,int b)//used to perform the common operations
	{
		System.out.println("add(int a,int b) is execute&& result ->"+(a+b));
	}
	public void add(int a,int b,int c)//change in size of argument
	{
		System.out.println("add(int a,int b,int c) is execute&& result ->"+(a+b+c));
	}
	public void add(double a,double b)//change in type of argument
	{
		System.out.println("add(double a,double b) is execute&& result ->"+(a+b));
	}
	public void add(int a,double b)//change in sequence of argument
	{
		System.out.println("add(int a,double b) is execute&& result ->"+(a+b));
	}
	public void add(double a,int b)//change in sequence of argument
	{
		System.out.println("add(double a,int b) is execute&& result ->"+(a+b));
	}
}
public class Overloading 
{
	public static void main(String [] a)
	{
		System.out.println("program starts...");
		Addition sum=new Addition();
		sum.add(10,10);
		sum.add(10,10,10);
		sum.add(10.55,10.55);
		sum.add(10,10.555);
		sum.add(10.55,10);
		
		System.out.println("program ends...");
	}
}
