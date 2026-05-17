package O5_Constructors;

class Demo3
{
	Demo3()
	{
		System.out.println("executing constructor");
		System.out.println("this->"+this);//this point to current object we are using
	}	
}
public class This_operator 
{	
	public static void main(String [] args)
	{
		Demo3 d1=new Demo3();
		System.out.println(d1);
		System.out.println();
		
		Demo3 d2=new Demo3();
		System.out.println(d2);
		System.out.println();
		
		Demo3 d3=new Demo3();
		System.out.println(d3);
	}
}
