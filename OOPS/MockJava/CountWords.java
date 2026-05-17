package MockJava;
import java.util.Scanner;
public class CountWords 
{
	public static void countWords(String s)
	{
		char [] c=s.toCharArray();
		int count =1;
		for(int i=0;i<c.length;i++)
		{
			if(c[i]==' ')
			{
				//System.out.println("space");
				count++;
			}
		}
		System.out.println("sentence : "+s+" has "+count+" words");
	}

	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter string");
		String s1=s.next();
		char c[]=s1.toCharArray();
		for(int i=0;i<s1.length();i++)
		{
			System.out.println(c[i]);
		}
		//countWords(s1);
		
		
	}

}
