package TechMock;
import java.util.Scanner;

public class Question4 
{
	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter the number");
		int n=s.nextInt();
		int f1=0;
		int f2=1;
		int f3;
		int i=0;
		while(i<n)
		{
			f3=f1+f2;
		f1=f2;
		f2=f3;
		System.out.println(f3);
		i++;
		}
			
	}
}
