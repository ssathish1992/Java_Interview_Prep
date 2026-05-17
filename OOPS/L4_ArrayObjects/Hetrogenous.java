package L4_ArrayObjects;
class food
{
	String name;
	int price;
	int quantity;
	public food(String name, int price, int quantity) {
		super();
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}
	@Override
	public String toString() {
		return "food [name=" + name + ", price=" + price + ", quantity=" + quantity + "]";
	}
	
}
class Electronic
{
	String name;
	int price;
	String brand;
	public Electronic(String name, int price, String brand) {
		super();
		this.name = name;
		this.price = price;
		this.brand = brand;
	}
	@Override
	public String toString() {
		return "Electronic [name=" + name + ", price=" + price + ", brand=" + brand + "]";
	}
	
}
public class Hetrogenous {
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		Object cart[] = new Object[5];
		cart[0]= new food("pizza", 300, 2);
		cart[1]= new food("burger", 250, 1);
		cart[2]= new Electronic("charger", 200, "apple");
		cart[3]= new Electronic("mobile", 8999, "Redmi 3s");
		cart[4]= new food("coke", 30, 1);
		for(int i=0; i<cart.length;i++)
		{
			System.out.println(cart[i]);
		}

		System.out.println("program ends...");
	}

}
