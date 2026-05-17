package OO12_Abstract_And_Interface;
interface Interface1
{
	public void method1();
}
interface Interface2 extends Interface1
{
	public  void method1();//only one method is declared two times
	public void method2();
}
class Implement  implements Interface2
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
public class InterfaceMultilevel {
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		Implement im1= new Implement();
		im1.method1();
		im1.method2();
		System.out.println("program ends...");
	}

}
