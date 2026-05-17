package BS4_Looping;

public class If_Inside_For 
{
	public static void main(String[] args)
	{
		int count;
				
		for(count=1; count<=100; count++)
		{
			if(count%10==0)
			System.out.println(count);
		}
	}

}
