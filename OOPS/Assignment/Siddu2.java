package Assignment;
import java.util.Scanner;

public class Siddu2
{

	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		String s1="abcde";
		String s2="zxymn";
		System.out.println("enter string :");
		String s3=s.next();
		
		for(int index=0;index<1;index++)
		{
			if(s3.charAt(index)==s1.charAt(index))
			{
				for(int i=s3.length()-1;i>=0;i--)
				{
				System.out.print(s2.charAt(i));
				
				}
			}
		}
		//System.out.println(s3);
	}
}
