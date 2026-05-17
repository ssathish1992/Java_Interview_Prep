import java.util.Arrays;
import java.util.Scanner;

public class MY_PrimenNumber {

	public static void main(String[] args) {

	System.out.println("Enter the number");
	Scanner s = new Scanner(System.in);
	int n = s.nextInt();
	
	boolean flag = true;
	
	if(n==1||n==2)
	{
		flag=true;
	}
	
	
	for(int i=2; i<=n/2;i++)
	{
		if(n%i==0)
		{
			flag=false;
			break;
		}
		flag = true;
		
	}
	
	
	if(flag)
	{System.out.println("Prime");}
	else
	{System.out.println("Not Prime");}
	
	
	
	}

}