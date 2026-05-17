package ExecutionMock;
import java.util.Scanner;

public class Count_vowels {

	public static void main(String[] args) {
		Scanner s= new Scanner(System.in);
		System.out.println("enter the string ");
		String s1=s.next();
		int vowels=0;
		int consnt=0;
		int num=0;
		for (int i = 0; i < s1.length(); i++) 
		{
			if(s1.charAt(i)=='a'||s1.charAt(i)=='e'||s1.charAt(i)=='i'||s1.charAt(i)=='o'||s1.charAt(i)=='u')
			{
				vowels++;
			}
			else if(s1.charAt(i)>0||s1.charAt(i)<9)
			{
				num++;
			}
			else 
			{
				consnt++;
			}
		}
		System.out.println("number of digits are -> "+s1.length());
		System.out.println("vowels are -> "+vowels);
		System.out.println("consnt are -> "+consnt);
		System.out.println("numbers are -> "+num);
	}

}
