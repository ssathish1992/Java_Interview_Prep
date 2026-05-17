package O5_Constructors;

public class Constructor 
{

	int i=1;
	//System.out.println("executing constructor");->error
	// inside scope of class we can only write method and data or constructor(spl method)
	
	//constructor name should be class name without return type
	public Constructor()//used to intialize && load all non static members to object
	{
		System.out.println("executing constructor");
		System.out.println(i+" -> time");//it will intialize again because whole code is executing
		i++;
		System.out.println(i);
	}
	public static void main(String [] args)
	{
		Constructor c1= new Constructor();//constructor will be executed by creating the object
		Constructor c2= new Constructor();//constructor will be executed by creating the object
		Constructor c3= new Constructor();//constructor will be executed by creating the object
		Constructor c4= new Constructor();//constructor will be executed by creating the object

	}
}
