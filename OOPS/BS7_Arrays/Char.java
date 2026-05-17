package BS7_Arrays;

public class Char 
{
	public static void main(String[] args)
	{
		char[] c1=new char[10];
		c1[0]='h';
		c1[1]='s';
		c1[2]='e';
		c1[3]='r';
		c1[4]='a';
		c1[5]='h';
		c1[6]='d';
		c1[7]='n';
		c1[8]='u';
		c1[9]='s';
		int s=c1.length-1;
		for(int index=0; index<=s; index++)
		{
			System.out.println("c1["+index+"] ->"+c1[index]);
		}
		System.out.println("reverse by starting index from last");
		for(int index=s; index>=0; index--)
		{
			System.out.println("c1["+index+"] ->"+c1[index]);
		}
	}
}
