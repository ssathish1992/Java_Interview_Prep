package BS5_Methods;

public class Non_Static 
{
	public void display()
	{
		System.out.println("executing display() method");
		System.out.println("sundharesh");
		return;
	}
	public void view(int arg1)
	{
		System.out.println("executing view() method");
		System.out.println("value passd to view() method is "+arg1);
		return;
	}
	public static void main (String []args)
	{
		System.out.println("program starts...");
		
		Non_Static ns=new Non_Static();//object to access non static members of class
		ns.display();//calling method -> object refernce with(.operator)
		ns.view(8);
		
		System.out.println("program ends...");
	}
}
