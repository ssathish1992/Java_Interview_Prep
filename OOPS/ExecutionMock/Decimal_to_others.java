package ExecutionMock;
import java.util.Scanner;

public class Decimal_to_others 
{

	public static String convert(int dec,int b)
	{
		String cn="";
		while(dec>0)
		{
			int r=dec%b;
			if(r<=9)
			{
				cn=r+cn;
			}
			else
			{
				cn=(char)(r+55)+cn;
			}
			dec=dec/b;
		}
		return cn;
	}
	public static void main(String[] args) 
	{
		Scanner s= new Scanner(System.in);
		System.out.println("enter the number");
		int num=s.nextInt();
		System.out.println("enter the base");
		int base=s.nextInt();
		String s1=convert(num,base);
		System.out.println(s1);
		

	}

}
