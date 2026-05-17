package O5_Constructors;

class Demo1
{
	Demo1()
	{
		System.out.println("executing Demo1() constructor");
	}
	Demo1(int a1)
	{
		System.out.println("executing Demo1(int a1) constructor");
	}
	Demo1(int a1,double a2)
	{
		System.out.println("executing Demo1(int a1,double a2) constructor");
	}
	Demo1(char a2,int a1)
	{
		System.out.println("executing Demo1(char a2,int a1) constructor");
	}
	Demo1(int a1,char a2)
	{
		System.out.println("executing Demo1(int a1,char a2) constructor");
	}
}
public class Overloading 
{

	public static void main(String [] args)
	{
		Demo1 d1= new Demo1();
		Demo1 d2= new Demo1(4);
		Demo1 d3= new Demo1(4,5.2);
		Demo1 d4= new Demo1('e',3);
		Demo1 d5= new Demo1(3,'f');
	}
}
