package Assignment;

public class Power_bank 
{
	public static void main(String[] args)
	{
		int mah;
		mah=6000;
		if((mah>=1000)&&(mah<=2000))
		{
			System.out.println("power bank rate is 100");
			
		}
		else if((mah>=3000)&&(mah<=4000))
		{
			System.out.println("power bank rate is 200");
			
		}
		else
		{
			System.out.println("do not buy");
		}
			
			
			
	}

}
