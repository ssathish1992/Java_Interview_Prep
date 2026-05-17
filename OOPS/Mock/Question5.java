package Mock;
import java.util.Scanner;
public class Question5 
{
	public static String sort(String s)
	{
		char c[]=s.toCharArray();
		String s2="";
		for (int i=0;i<c.length;i++)
		{
			for(int j=i+1;j<c.length;j++)
			{
				if(c[i]>c[j])
				{
					char t=c[i];
					c[i]=c[j];
					c[j]=t;
				}
			}
		}
		for(int i=0;i<c.length;i++)
		{
			s2=s2+c[i];
		}
		return s2;
		
	}
	public static void main(String [] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter 1 string");
		String s1=s.next();
		System.out.println("enter 1 string");
		String s2=s.next();
		s1.toLowerCase();
		s2.toLowerCase();
		s1=sort(s1);
		s2=sort(s2);
		if(s1.equals(s2))
		{
			System.out.println("anagram");
		}
		else
		{
			System.out.println("not a anagram");
		}
	}
}
