package StringTest;
import java.util.Scanner;

public class Pro3 {

	public static void main(String[] args) 
	{
		Scanner scn= new Scanner(System.in);
		System.out.println("enter string");
		String s1=scn.next();
		String s="appers";
		String red="red";
		String blue="blue";
		String s3=s1.substring(0, 4);
		if(s3.equalsIgnoreCase(red)||s3.equalsIgnoreCase(blue))
		{
			System.out.println("appers");
		}
	
	}

}
