package StringTest;
import java.util.Scanner;
public class Program1 
{

	static int countXX(String str) 
	{
	int count = 0;
	for(int i=0;i<str.length();i++)
	{
	  if(str.charAt(i)=='x'&&((i<str.length()-1&&str.charAt(i+1)=='x')))
	  count++;
	}
	if(count ==-1)
	return 0;
	else
	return count;
	}
	public static void main(String[] args)
	{

		Scanner s=new Scanner(System.in);

		String s1=s.next();
		int n=countXX(s1);
		System.out.println(n);
	}

}
