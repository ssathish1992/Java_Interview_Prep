package BS4_Looping;

public class Nested_For 
{
	public static void main(String[] args)
	{				
		for(int i=1; i<=3; i++)
		{
			System.out.println("executing outer for loop"+i);
			       for(int j=1; j<=3; j++)
			       {
				     System.out.println("executing inner for loop"+j);
			       }
			System.out.println("");
		}
	}
}
