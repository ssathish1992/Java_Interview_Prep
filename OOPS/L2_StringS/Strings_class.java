package L2_StringS;

public class Strings_class {
	public static void main(String[] args) 
	{
		System.out.println("program starts...");
		String s1="java";
		String s2="java";
		System.out.println(s1);//call toString() implicitly
		System.out.println(s2.toString());//toString() overrided in String class
		System.out.println("hascode of s1->"+s1.hashCode());
		System.out.println("hascode of s2->"+s2.hashCode());
		System.out.println("using equals operator ->"+(s1==s2));// it is comparing hascode
		System.out.println("using equals method ->"+s1.equals(s2));//equals() also overided-> it have to compare hascode
		System.out.println("program ends...");
	}
}
