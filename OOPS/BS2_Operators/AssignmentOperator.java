package BS2_Operators;

public class AssignmentOperator 
{

	public static void main(String [] args)
	{
		System.out.println("program starts...");
		int a;
		a=10;//assign value to variable
		System.out.println("value of a is ->"+a);
		
		a+=20;//assign value to variable like ->a=a+value;
		System.out.println("value of a+=20 is ->"+a);
		
		
		a-=10;//assign value to variable like ->a=a-value;
		System.out.println("value of a-=10 is ->"+a);

		a*=30;//assign value to variable like a=a*value;
		System.out.println("value of a*=30 is ->"+a);

		a/=10;//assign value to variable like a=a/value;
		System.out.println("value of a/=10 is ->"+a);
		
		a&=10;//assign value to variable like a=a&value;
		System.out.println("value of a&=10 is ->"+a);
		
		a|=10;//assign value to variable like a=a|value;
		System.out.println("value of a|=10 is ->"+a);

		a^=10;//assign value to variable a=a^value;
		System.out.println("value of a^=10 is ->"+a);
		System.out.println("program ends...");
	}
}
