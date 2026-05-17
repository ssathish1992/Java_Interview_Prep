package Assignment;
import java.util.Scanner;
public class Calculator 
{
	public static double add(double n1,double n2)
	{
		System.out.println("add() method executing");
		double ad = n1+n2;
		return ad;
	}
	public static double sub(double n1,double n2)
	{
		System.out.println("sub() method executing");
		double sb=n1-n2;
		return sb;
	}
	public static double mul(double n1,double n2)
	{
		System.out.println("mul() method executing");
		double ml=n1*n2;
		return ml;
	}
	public static double divd(double n1,double n2)
	{
		System.out.println("divd() method executing");
		double ad=n1/n2;
		return ad;
	}
	public static void main(String[] args)
	{
		System.out.println("program starts ...");
		Scanner scn=new Scanner(System.in);
		System.out.println("enter num 1");
		double n1=scn.nextDouble();
		System.out.println("enter num2");
		double n2=scn.nextDouble();
		System.out.println("1.addition");
		System.out.println("2.subtraction");
		System.out.println("3.multiply");
		System.out.println("4.divide");
		System.out.println("enter choice");
		int choice=scn.nextInt();
		switch(choice)
		{
		case 1 :System.out.println("entered two integers to add are "+n1+" and "+n2);
				double a=add(n1,n2);
				System.out.println("result is "+a);
				break;
		case 2 :System.out.println("entered two integers to subtract are  "+n1+" and "+n2);
				double b=sub(n1,n2);
				System.out.println("result is "+b);
				break;
		case 3 :System.out.println("entered two integers to mul are "+n1+" and "+n2);
				double c=mul(n1,n2);
				System.out.println("result is "+c);
				break;
		case 4 :System.out.println("entered two integers to divd are  "+n1+" and "+n2);
				double d=divd(n1,n2);
				System.out.println("result is "+d);
				break;
		default :System.out.println("given choice is wrong");
		}
		
		
		
		System.out.println("program ends ...");
	}

}
