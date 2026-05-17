package OO12_Abstract_And_Interface;
interface Interface
{
   static final double PI=3.14;//becuase every class should have same value none can change
	//only data members are static and final not methods
   String s="interface";//also static and final compiler implicitly writes
 
   public static void method1()//we can write concrete method inside interface only static method
   {
	  System.out.println("executing method1() of interface"); 
   }
   public void method2();
}
 class implementing implements Interface
{
	@Override
	public void method2() 
	{
		System.out.println("executing method2() in implementing class");		
	}
	
}
public class InterfaceSingle {
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		Interface.method1();
		implementing i1= new implementing();
		i1.method2();
		System.out.println(i1.PI);//static member can also call using object
		//i1.method1();-> only static data member not static methods
		System.out.println(Interface.PI);
		Interface.method1();
		System.out.println("program ends...");
	}

}
