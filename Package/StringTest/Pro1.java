package StringTest;

public class Pro1 
{

	public  boolean equals(Pro1 a)
	{
		System.out.println("overided equals () of object claass in pro1");
		return false;
	}
	public  String toString()
	{
		System.out.println("overided equals () of object claass in pro1");
		return "s";
	}
	public  int hashCode()
	{
		System.out.println("overided equals () of object claass in pro1");
		return 0;
	}


	public static void main(String[] args)
	{
		Pro1 p1=new Pro1();
		Pro1 p2=new Pro1();
		System.out.println(p1.hashCode());
		System.out.println(p1.toString());
		System.out.println(p1.equals(p2));
		

	}

}
