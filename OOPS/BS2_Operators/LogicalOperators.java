package BS2_Operators;

public class LogicalOperators {

	public static void main(String[] args) 
	{

		System.out.println("program starts...");
		System.out.println("always returns boolean value");
		System.out.println("used when we have to check two conditions");
		System.out.println("logical && operator");
		System.out.println("5>10 && 5<10 "+(5>10 && 5<10));
		System.out.println("5>4 && 5<10 "+(5>4 && 5<10));
		System.out.println("5>10 && 5<4"+(5>10 && 5<4));
		
		System.out.println("logical || operator");
		System.out.println("5>10 || 5<10 "+(5>10 || 5<10));
		System.out.println("5>10 || 5<4 "+(5>10 || 5<4));
		System.out.println("5>4 || 5<10 "+(5>4 || 5<10));
		System.out.println("program ends...");

	}

}
