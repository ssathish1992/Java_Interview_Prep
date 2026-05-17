package ExecutionMock;
import java.util.Scanner;

public class Recuersion_Factorial {

	public static int factorial(int a)
	{ 
		int fact=1;
		if(a>0)
		fact=a*factorial(a-1);
		return fact;
	}
	public static void main(String[] args) 
	{
		Scanner s= new Scanner(System.in);
		System.out.println("enter number");
		int num=s.nextInt();
		int fact=factorial(num);
		System.out.println("factorial is "+fact);
	}

}
