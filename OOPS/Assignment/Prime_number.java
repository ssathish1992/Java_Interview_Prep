package Assignment;

public class Prime_number 
{
	public static void main (String[] args)
	{
		for(int i=1; i<=100; i++)
		{
			boolean it_is_prime=true;
			for(int j=2; j<i/2; j++)
			{
				if(i%j==0)
				{
					it_is_prime=false;
					break;
				}
			}
			if(it_is_prime&&i!=1)
				System.out.println(i+" ");
		}
	}
	

}
