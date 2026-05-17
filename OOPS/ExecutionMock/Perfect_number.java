package ExecutionMock;
import java.util.Scanner;
public class Perfect_number {

	public static void main(String[] args) 
	{
		Scanner s= new Scanner(System.in);
		System.out.println("enter max number");
		int n=s.nextInt();
		for (int values = 1; values <=n; values++) 
		{
			int sum=0;
			for (int divisor = 1; divisor <=values/2; divisor++) 
			{
				if(values%divisor==0)
				{
					sum=sum+divisor;
				}
			}
			if(sum==values)
			{
				System.out.println("perfect number is-> "+values);
			}
		}
	}

}
