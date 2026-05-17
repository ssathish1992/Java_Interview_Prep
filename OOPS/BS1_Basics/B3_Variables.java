package BS1_Basics;

public class B3_Variables 
{
	int a;// a->identifier{using this identifier we are identifying the variable}
			// so a is a variable{variable is a type of identifier}
	double b;//b is variable
			// all rules apply for identifier should be followed by variable 
	
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		Double a;//same name but both are in different scope// this a scope only in this main method
		int b;//same name but both are in different scope// this a scope only in this main method
		
		///******** USAGE OF VARIABLE *************// 3 STEPS
		
		int c;//1.Declaration syntax-> [ data_type variable name ]
		
		b=20;// // 2. Initialisation according to data type {b should be integer value}
		a=10.22;//{a is double so we have to initialise with float or int value}
		c=20;		
		int d=30;// declaration and intisilisation in same line
		System.out.println("value of : a-> "+a+" b-> "+b+" c-> "+c+" d-> "+d);
		
		int sum1;
		sum1=b+c;// 3. Utilisation
		System.out.println("sum1-> "+sum1);
		//sum1=a+b;-> will throw error because sum return double value cant store inside sum integer type
		
		double sum2=a+b;//3 steps in one line
		System.out.println("sum2-> "+sum2);
		// if you operate with two differnt data type result will be in form of higher data type
		
		a=20.33;// reintialisation delete old value and store new value from this line of code
		b=90;
		c=77;
		d=100;
		System.out.println("valu of : a-> "+a+" b-> "+b+" c-> "+c+" d-> "+d);
		System.out.println("program ends...");

	}
}
