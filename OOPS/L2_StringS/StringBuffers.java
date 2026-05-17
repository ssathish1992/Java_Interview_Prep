package L2_StringS;
//only the equals() method is overrided in StringBuffer class
//same implementation for StringBuilder but methods are thread safe and sycronized
public class StringBuffers {
	public static void main(String[] args) 
	{
		StringBuffer sb1= new StringBuffer("Hello");
		System.out.println(sb1);
		StringBuffer sb2= new StringBuffer("Hello");
		System.out.println(sb2);
		
		System.out.println("sb1.equals(sb2) -> "+sb1.equals(sb2));//not override
		System.out.println("sb1==sb2 -> "+(sb1==sb2));
		
		StringBuffer refsb1=sb1;
		sb1.append("world");
		System.out.println("after appending -> "+sb1);
		System.out.println("refsb1==sb1 -> "+(refsb1==sb1));//same object
	}
}
