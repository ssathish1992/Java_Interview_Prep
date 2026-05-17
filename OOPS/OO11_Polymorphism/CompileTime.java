package OO11_Polymorphism;

class Addition
{
	public void add(int a,int b)
	{
		System.out.println("add(int a,int b) is execute&& result ->"+(a+b));
	}
	public void add(int a,int b,int c)
	{
		System.out.println("add(int a,int b,int c) is execute&& result ->"+(a+b+c));
	}
	public void add(double a,double b)
	{
		System.out.println("add(double a,double b) is execute&& result ->"+(a+b));
	}
	public void add(int a,double b)
	{
		System.out.println("add(int a,double b) is execute&& result ->"+(a+b));
	}
	public void add(double a,int b)
	{
		System.out.println("add(double a,int b) is execute&& result ->"+(a+b));
	}
}
public class CompileTime 
{
	public static void main(String [] a)
	{
		System.out.println("program starts...");
		Addition sum=new Addition();
		sum.add(10,10);//based on argument method is changing its behaviour
		sum.add(10,10,10);//happen in compile time only
		sum.add(10.55,10.55);//static binding
		sum.add(10,10.555);
		sum.add(10.55,10);
		
		System.out.println("program ends...");
	}
}
