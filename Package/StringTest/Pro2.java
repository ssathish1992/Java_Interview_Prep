package StringTest;
import java.util.Scanner;
public class Pro2 {

	public static void main(String[] args) 
	{

		Scanner scn= new Scanner(System.in);
		System.out.println("enter string");
		String s1=scn.next();
		String bad="bad";
		String s3=s1.substring(0, 3);
		String s4=s1.substring(1, 4);
		if(s3.equalsIgnoreCase(bad)||s4.equalsIgnoreCase(bad))
		{
			System.out.println("appers");
		}
	}

}
