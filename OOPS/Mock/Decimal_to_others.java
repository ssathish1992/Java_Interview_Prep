package Mock;

public class Decimal_to_others 
{

	public static String convert(int dec,int b)
	{
		String cn="";
		while(dec>0)
		{
			int r=dec%b;
			if(r<=9)
			{
				cn=r+cn;
			}
			else
			{
				cn=(char)(r+55)+cn;
			}
			dec=dec/b;
		}
		return cn;
	}
	public static void main(String[] args) 
	{
		String s1;
		s1=convert(666,16);
		System.out.println(s1);
		

	}

}
