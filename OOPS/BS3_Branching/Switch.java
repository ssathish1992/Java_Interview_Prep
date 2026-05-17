package BS3_Branching;

import java.util.Scanner;

public class Switch 
{
	public static void main(String[] args)
	{
		System.out.println("=================================");
		System.out.println("code        movie name");
		System.out.println("1.          kabali");
		System.out.println("2.          baasha");
		System.out.println("3.          theri");
		System.out.println("4.          vedhalam");
		System.out.println("5.          i");
		int moviecode;
		System.out.println("enter movie code");
		Scanner scn=new Scanner(System.in);//for taking input from user
		moviecode=scn.nextInt();
		
		switch(moviecode)
		{
			
		case 1: System.out.println("kabali price is 150");
		break;
		case 2: System.out.println("baasha price is 180");
		break;
		case 3: System.out.println("theri price is 50");
		break;
		case 4: System.out.println("vedhalam price is 1500");
		break;
		case 5: System.out.println("i price is 500");
		break;
		default : System.out.println("invalid movie code");//if choice not matchs default will execute
		}
	}
}
