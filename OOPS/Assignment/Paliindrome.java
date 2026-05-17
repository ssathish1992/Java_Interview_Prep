package Assignment;
import java.util.Scanner;
public class Paliindrome 
{

	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter a string");
		
		String s1=s.next();
		String s2="";
		
		int address_size=s1.length()-1;
		for(int index=address_size; index>=0; index--)
		{
			s2=s2+s1.charAt(index);
			System.out.println(s2);
		}
		
		if(s1.equalsIgnoreCase(s2))
		{
			System.out.println("The string is a palindrome");	
		}
		else
		{
			System.out.println("The string is not a palindrome");
			System.out.println("");
		}
	}
}
