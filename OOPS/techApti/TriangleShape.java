package techApti;


public class TriangleShape {

	public static void main(String[] args) 
	{
		int n=9;
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				if(i>=n/2)
				if(i==n||(i+j==n-1)||i==j||i==n-1)
				{
					System.out.print("*");
					
				}
				else
				{
					System.out.print(" ");
				}
			}System.out.println();
		}

	}

}
