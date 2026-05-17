import java.util.Scanner;

public class My_CreateIntArrayAndPrint {

	public static void main(String[] args) {
		
	int[] a = new int[5];
	char[] c = new char[5];
	String[] str = new String[5];
	int n=5;
	
	Scanner s = new Scanner(System.in);
	
	
	for(int i=0;i<n; i++)
	{
		System.out.println("Enter value for in Array");
		a[i]=s.nextInt();
		
	}
	
		
	System.out.println(a);
		
	
	
	
	
	for(int j = 0;  j<a.length;j++) {
				System.out.println(a[j]);}
	
}
}