package OO10_PassingAndReturn_OBJECT;
class demo
{
	public static demo createobj()//this should be static only
	{
		demo d1= new demo();
		return d1;
	}
}
public class Return_object {
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		demo d1=demo.createobj();
		demo d2=demo.createobj();
		System.out.println("program ends...");
	}

}
