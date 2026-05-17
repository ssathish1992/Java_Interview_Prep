package O2_Reference_variable;

class Demo5
{
	int a;
	public void test()
	{
		System.out.println("executing test() of demo class");
	}
}
class Sample
{
	double b;
	public void display()
	{
		System.out.println("executing display() of demo Sample");
	}
}

public class ReferenceVariable2 
{

	public static void main(String [] args)
	{
		Demo5 d1=new Demo5();
		Demo5 d2=d1; // both reference pointing to same object
		System.out.println(d1);//string representaion of the object
		System.out.println(d2);
		d1.a=10;//reintialisation of a using d1 will change a value in object irrespective of reference
		System.out.println("value of a using d1 "+d1.a);
		System.out.println("value of a using d2 "+d2.a);
		
		d2.a=20;
		System.out.println("value of a using d1 "+d1.a);
		System.out.println("value of a using d2 "+d2.a);
		
		Sample s1=new Sample();
		Sample s2=new Sample();//both pointing to different object
		
		System.out.println(s1);
		System.out.println(s2);
		s1.b=10;//first object b value is changed 
		System.out.println("value of b using s1 "+s1.b);
		System.out.println("value of b using s2 "+s2.b);//not the s2 pointing object
		
		s2.b=20;
		System.out.println("value of b using s1 "+s1.b);
		System.out.println("value of b using s2 "+s2.b);


	}
}
