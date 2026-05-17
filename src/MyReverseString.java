import java.util.Scanner;

public class MyReverseString {

	
	public static void main(String[] args) {
		
		System.out.println("Enter the string");
		
		Scanner s = new Scanner(System.in);
		//String str = s.next();
		
		String str = s.nextLine();
		
		/*
		 * First approch.
		System.out.println("str ->"+str);
		System.out.println("Length of string "+str.length());
		char[] a = str.toCharArray();
		
		System.out.println("Length of char array "+a.length);
		
		for(int i=a.length-1; i>=0; i--)
		{
			System.out.print(a[i]);
		}
			
		*/
		
		//Second approch
		
		String[] sArr = str.split("");
		
		
		for(int i=sArr.length-1;i>=0;i--)
		{
			System.out.print(sArr[i]);
		}
		
	}
}
