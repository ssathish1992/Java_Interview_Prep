package O7_A_Composition;
class car
{
	Engine e1;
	double price;
	String brand;
	String color;
	String model;
	public car(Engine e1, double price, String brand, String color, String model) 
	{
		super();
		this.e1 = e1;
		this.price = price;
		this.brand = brand;
		this.color = color;
		this.model = model;
	}
}
class Engine
{
	String mftr;
	double power;
	String engtype;
	public Engine(String mftr, double power, String engtype) 
	{
		super();
		this.mftr = mftr;
		this.power = power;
		this.engtype = engtype;
	}	
}
public class Example 
{
	public static void main(String[] a)
	{
		System.out.println("program starts...");		
		Engine e1=new Engine("AUDI", 10000, "petrol");
		Engine e2=new Engine("AUDI", 9000, "desel");
		Engine e3=new Engine("BUGGATTI", 20000, "petrol");		
		car c1=new car(e1, 5000000, "AUDI", "white", "a7");
		car c2=new car(e1, 5000000, "AUDI", "black", "a7");
		car c3=new car(e2, 4000000, "AUDI", "white", "a7");
		car c4=new car(e3, 8000000, "BUGGATTI", "white", "veiron");
		car c5=new car(e3, 8000000, "BUGGATTI", "grey", "veiron");
		displaydetails(c1);
		displaydetails(c3);
		displaydetails(c5);
		System.out.println("program ends...");
	}
	public static void displaydetails(car c)
	{
		System.out.println("**********CAR DETAILS**********");
		System.out.println("Brand of the car is -> "+c.brand);
		System.out.println("price of the car is -> "+(int)c.price+" rupees");
		System.out.println("color of the car is -> "+c.color);
		System.out.println("model of the car is -> "+c.model);
		System.out.println();
		System.out.println("********ENGINE DETAILS**********");
		System.out.println("mftr of the Engine is -> "+c.e1.mftr);
		System.out.println("power of the Engine is -> "+(int)c.e1.power+" rpm");
		System.out.println("engtype of the Engine is -> "+c.e1.engtype);
		System.out.println();
	}
}
