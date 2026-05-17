package O3_GlobalANDLocal;

public class GlobalAndLocal_variables 
{
	static int a;//global variable
	public static void test()
	{
		int a=50;//local variable
		System.out.println("value of a in test()-> "+a);//this cannot be accesed by outside of this method
	}
	
	public static void main(String[] args)
	{
		int a=10;//local variable
		System.out.println(a);//jvm gives preference to local variable only if same name
		GlobalAndLocal_variables.test();
		System.out.println(a);
		
	}

}
