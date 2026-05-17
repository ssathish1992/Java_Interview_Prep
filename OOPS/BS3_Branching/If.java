package BS3_Branching;

public class If 
{
	public static void main(String[] args)
	{
		System.out.println("program starts...");
		int n=5;
		if(n<100)//inside if we can only write condition using conditional operator return boolean value
		{//enter this block if the condition returns boolean==true;
			System.out.println("executing 1st block");
			System.out.println("number "+n+" is less than 100");
		}
		
		if(n>100)//inside if we can only write condition using conditional operator return boolean value
		{// will not enter this block if the condition returns boolean==false;
			System.out.println("executing 2nd block");
			System.out.println("number "+n+" is greater than 100");
		}

		
		System.out.println("program ends...");
	}

}
