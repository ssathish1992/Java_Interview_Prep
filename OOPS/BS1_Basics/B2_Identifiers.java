package BS1_Basics; //Basics -> identifier{using this identifier we are identifying the package}

public class B2_Identifiers
{
	int a;// a->identifier{using this identifier we are identifying the variable}
	
	public static void main(String[] args) //main ->identifier{using this identifier we are identifying the method}
	{
		System.out.println("main is method which contains this code");
		System.out.println("program starts...");

		int a;//same name but both are in different scope
		a=10;		// this a scope only in this main method
		System.out.println("a is a identifier");
		System.out.println("value inside a is-> "+a);
		
		System.out.println("program starts...");
	}

}
// so in java identifier only be class name,method name, variable name
// 1-> IDENTIFIER CAN CONTAIN A-Z, a-z, 0-9, SPECIAL CHARCTERS LIKE $,#,_
// 2-> IT SHOULD NOT STARTS WITH NUMBERS BUT NUMBERS AFTER ALPHABETS
// 3-> CAN BE ANY LENGTH
// 4-> KEYWORDS CANNOT BE USED AS IDENTIFIERS
// 5-> TWO IDENTIFIER SHOULD NOT HAVE SAME NAME IN SAME SCOPE