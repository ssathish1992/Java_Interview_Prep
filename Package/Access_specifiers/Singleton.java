package Access_specifiers;
class Database
{
	private static Database ref;
	private Database()
	{
	}
	String b1="book1";
	public static Database getDBobject()
	{
		if(ref==null)
		{
			ref=new Database();
			return ref;
		}
		else
		{
			return ref;
		}
	}
}
public class Singleton {
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		Database db1= Database.getDBobject();
		Database db2= Database.getDBobject();
		System.out.println(db1.b1);
		System.out.println(db1);
		System.out.println(db2);
		System.out.println("program ends...");
	}

}
