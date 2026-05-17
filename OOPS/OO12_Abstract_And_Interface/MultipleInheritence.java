package OO12_Abstract_And_Interface;
interface Interface1a
{
	public void method1();
}
interface Interface1b 
{
	public  void method1();//only one method is declared two times
	public void method2();
}
class Implement1 implements Interface1b,Interface1a //we can extend also but one
{
	@Override
	public void method1() 
	{
		System.out.println("executing method1 in implements");	
	}

	@Override
	public void method2() 
	{
		System.out.println("executing method2 in implements");			
	}
	
}
public class MultipleInheritence {
	public static void main(String[] args)
	{
		System.out.println("program starts...");
		Implement1 im1= new Implement1();
		im1.method1();
		im1.method2();
		System.out.println("program ends...");

	}

}
