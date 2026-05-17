import java.util.Iterator;
import java.util.Scanner;

public class My_FindDuplicateCharsInString {

public static void main(String[] args) {
	
	
	Scanner s= new Scanner(System.in);
	System.out.println("Enter the String");
	String str = s.next();
	
	char[] a = str.toCharArray();
	
	for(int i=0;i<str.length();i++)
	{
		for(int j=i+1;j<str.length();j++)
		{
			if(a[i]==a[j])
			{
				System.out.println(a[j]);
				
				//break;
			}
			
		}
		
	}
	
	
	
}


}

//1. Get the string
//2. get the length
//3. change the string to char array
//4. loop to get the values from char array
//5. create one more loop and compare with existing loop