package O9_Type_Casting;
/* 1.byte  ->  1 byte
 * 2.short ->  2 byte
 * 3.int   ->  4 byte
 * 4.long  ->  8 byte
 * 
 * 5.float ->  4 byte
 * 6.double->  8 byte
 * 
 * 7.char  ->  1 byte
 * 8.boolean-> 1 byte
*/
public class PrimitiveCasting 
{
	public static void main(String[] args) 
	{
		System.out.println("narrowing");
		double b=(double)10;//->int into double [INT << DOUBLE]
		int z='a';//char into int (int) compiler write implicitily [CHAR <<INT]
		System.out.println("b-> "+b);
		System.out.println("z-> "+z);
		
		System.out.println("widining");
		int i=(int) 10.77;//->double into int [DOUBLE >> INT]
		char j=(char)97;//int into char (casting) compiler implicitily [INT >> CHAR]
		System.out.println("i-> "+i);
		System.out.println("j-> "+j);
		
	}

}
