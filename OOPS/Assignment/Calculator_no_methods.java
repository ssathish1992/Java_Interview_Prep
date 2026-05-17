package Assignment;
import java.util.Scanner;

public class Calculator_no_methods 
{

	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("*******CALCULATOR*********");
		System.out.println("program starts ...");
		System.out.println("1.addition");
		System.out.println("2.subtraction");
		System.out.println("3.multiply");
		System.out.println("4.divide");
		System.out.println("enter choice");
		int choice=s.nextInt();
		switch(choice)
		{
		case 1 :System.out.println("enter 1st number ");
				int a1=s.nextInt();
				System.out.println("enter 2nd number ");
				int a2=s.nextInt();
				int a=a1+a2;
				System.out.println("result is "+a);
				break;
		case 2 :System.out.println("enter 1st number ");
				int b1=s.nextInt();
				System.out.println("enter 2nd number ");
				int b2=s.nextInt();
				int b=b1+b2;
				System.out.println("result is "+b);
				break;
		case 3 :System.out.println("enter 1st number ");
				int c1=s.nextInt();
				System.out.println("enter 2nd number ");
				int c2=s.nextInt();
				int c=c1*c2;
				System.out.println("result is "+c);
				break;
		case 4 :System.out.println("enter 1st number ");
				double d1=s.nextInt();
				System.out.println("enter 2nd number ");
				double d2=s.nextInt();
				double d=d1/d2;
				System.out.println("result is "+d);
				break;
	
				
		}
		
		
		
		System.out.println("program ends ...");
	}

}


