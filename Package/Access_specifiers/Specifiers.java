package Access_specifiers;
class Sample1
{
	protected int a=100;
	private int b=200;
	int c=300;
	public int d=400;
}
public class Specifiers {
	public static void main(String[] args)
	{
		System.out.println("program starts...");
		Sample1 s1= new Sample1();
		System.out.println("protected a->"+s1.a);
		System.out.println("public member d->"+s1.d);
		System.out.println("default member"+s1.c);
		System.out.println("private member-> we cannot acess");
		System.out.println("program ends...");
	}

}
