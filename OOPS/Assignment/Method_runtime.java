package Assignment;
import java.util.Scanner;
public class Method_runtime 
{
	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		int a=add(4,5);		//can i able to give this arguments in runtime[with keyboard]
		System.out.println(a);
	}
	public static int add(int n1,int n2)
	{
		System.out.println("add() executing");
		int a=n1+n2;
		return a;
		
	
	}
}
