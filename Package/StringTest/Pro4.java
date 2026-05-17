package StringTest;
import java.util.Scanner;

public class Pro4 {

	public static void main(String[] args) 
	{

		Scanner scn= new Scanner(System.in);
		System.out.println("enter string");
		String s1=scn.next();
		char c[]=s1.toCharArray();
		if(c[c.length-1]=='y'||c[c.length-2]=='l')
		{
			System.out.println("appers");
		}
	}

}
