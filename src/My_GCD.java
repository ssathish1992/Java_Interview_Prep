import java.util.Scanner;

public class My_GCD

{
	public static int getGCD(int a, int b) {

		while (b != 0) {
			int temp = b;
			b = a % b;
			a = temp;
		}
		return a;
	}
	
	public static void main(String[] args) 
	{
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the First value");
		int a = s.nextInt();
		System.out.println("Enter the First value");
		int b = s.nextInt();
		
		
		System.out.println("GCD for given numbers is "+My_GCD.getGCD(a, b));
		
	



}
}