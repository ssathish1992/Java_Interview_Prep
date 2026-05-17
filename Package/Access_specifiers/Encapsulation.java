package Access_specifiers;
class demo
{
	private int a;
	private String s;
	public demo(int a, String s) {
		super();
		this.a = a;
		this.s = s;
	}
	public int geta()
	{
		return a;
	}
	public void seta(int a)
	{
		this.a=a;
	}
	public String gets()
	{
		return s;
	}
	public void sets(String s)
	{
		this.s=s;
	}
}
public class Encapsulation
{
	public static void main(String[] args)
	{
		System.out.println("program starts...");
		demo d1= new demo(10, "object1");
		System.out.println(d1.geta());
		System.out.println(d1.gets());
		d1.seta(100);
		System.out.println(d1.geta());
		d1.sets("object reintialized");
		System.out.println(d1.gets());
		System.out.println("program ends...");
	}

}
