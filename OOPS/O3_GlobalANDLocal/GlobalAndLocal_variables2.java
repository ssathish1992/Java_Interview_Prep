package O3_GlobalANDLocal;

public class GlobalAndLocal_variables2 
{

	static int x=0;
	static double b;
	static char c;
	static String d;
	static GlobalAndLocal_variables e;
	public static void main(String[] a)
	{
		System.out.println("program starts...");
		GlobalAndLocal_variables f;//no error but if we use give exception		
		System.out.println("valu of x is -> "+x);//default value for integer

		System.out.println("valu of b is -> "+b);//default value for double

		System.out.println("valu of c is -> "+c);

		System.out.println("valu of d is -> "+d);//string is object
		
		System.out.println("valu of e is -> "+e);//object default value is null
		
		//System.out.println("valu of f is -> "+f);->The local variable f may not have been initialized
	

		System.out.println("program ends...");

	}
}
