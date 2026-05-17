package BS5_Methods;

public class Static_Methods 
{
	public static void display()
	{
		System.out.println("executing display() method");
		System.out.println("sundharesh");
		return;// every method should return a value;
	}
	public static void view(int arg1)
	{
		System.out.println("executing view() method");
		System.out.println("value passd to view() method is "+arg1);
		//return; // for void compiler will implicitly write return statement
	}
	public static int add(int arg1,int arg2)
	{
		System.out.println("executing add(int arg1,int arg2) method");
		int result=arg1+arg2;
		return result;//returning a int type value
	}
	public static double sub(double arg1,double arg2)
	{
		System.out.println("executing sub(double arg1,double arg2) method");
		double result=arg1-arg2;
		return result;//returning a double type value
	}

	public static void main (String []args)
	{
		System.out.println("program starts...");
		Static_Methods.display(); //calling the method-> [using class_name with(.operator)]
		Static_Methods.view(22);  //method will execute only if it is called
		
		int r1=Static_Methods.add(2,3);//returning value should be stored inside same return datatype
		System.out.println(r1);
		
		double r2=Static_Methods.sub(22.33,34.55);//returning value should be stored inside same return datatype
		System.out.println(r2);
		
		System.out.println("program ends...");
	}
}
