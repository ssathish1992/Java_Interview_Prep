package Programming_appttitude;

public class A9_stars 
{

	public static void main(String[] args)
	{
		int n=7;
		int space=3;
		int star=1;
		for(int i=0;i<n;i++)
		{
			for(int k=0;k<space;k++)
			{
				System.out.print(" ");
			}
			for(int j=0;j<star;j++)
			{
				if(j==0||j==star-1)
					System.out.print("*");
				else
					System.out.print(" ");
			}
			if(i<n/2)
			{
				space--;
				star=star+2;
			}			
			else
			{
				space++;
				star=star-2;
			}
				
			System.out.println("");
			
		}	
	}
}
