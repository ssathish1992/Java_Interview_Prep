package BS8_StringsBasic;

public class Strings 
{

	public static void main(String [] args)
	{
		System.out.println("program starts...");
		String s1="Hello";// string is not a keyword
		String s2="World";// it is not a primitive datatype it is a class
		String s3="hello";
		String s4="world";
		
		//***********String has many inbuilt in methods***************//
		System.out.println(s1.length());//return size of string
		
		System.out.println(s1.charAt(2));//returns the charcter at index 2
		
		System.out.println(s1.concat(s2));// return cocated string
		
		System.out.println(s1.contains("lo"));//return boolean by comparing the passed value to string
		
		System.out.println(s1.endsWith("llo"));//return boolean by checking last index
		
		System.out.println(s2.startsWith("Wo"));//return boolean checking from 0 index
		
		System.out.println(s1.equals(s3));//string is case sensitive return boolean if same
		
		System.out.println(s1.toLowerCase());//make string to lower case
		
		System.out.println(s1.equalsIgnoreCase(s3));//ignores case sensitive
		
		char a [] =s3.toCharArray();//convert into char array
	}
}
