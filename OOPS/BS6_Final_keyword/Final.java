package BS6_Final_keyword;

public final class Final//cannot inherited 
{
	final static double  PI=3.141;//cannot reinitialise
	
	final public static void main(String[] args) //cannot override 
	{
		System.out.println("program starts...");
		System.out.println("PI value is -> "+PI);
		// PI=20;-> will through compile time error->//cannot reinitialise the final variable
		
		System.out.println("program starts...");
	}
}
