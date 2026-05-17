package BS3_Branching;

public class If_elseIf_else
{
	public static void main(String[] args)
	{
		int n=100;
		if(n<100)
		{//enter this block if the condition returns boolean==true
			System.out.println("number "+n+" is less than 100");
		}
		else if(n>100)
		{//check this condition now and //enter this block if the condition returns boolean==true;
		System.out.println("number "+n+" is greater than 100");
		}
		else
		{//enter this block if both condition returns boolean==true;
			System.out.println("number "+n+" is equal to 100");
		}
}

}
