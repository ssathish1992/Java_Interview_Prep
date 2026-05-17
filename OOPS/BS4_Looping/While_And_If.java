package BS4_Looping;

public class While_And_If 
{
	public static void main(String[] args)
	{
		int num=1;
		while(num<=100)
		{
			if((num%5==0)&&(num%2==0))
			{
			System.out.println(num);
			}
			num++;
		}
	}
}
