import java.util.Scanner;

public class My_factorial {
 public static void main(String[] args) {
	
	 System.out.println("Enter the Number");
	 Scanner s = new Scanner(System.in);
	 
	 int factorialNum = s.nextInt();
	 int factorialValue=1;
	 
	 for(int i=1;i<=factorialNum;i++)
	 {
		 
		 factorialValue = factorialValue*i;
		 
	 }
	 
	 
	 System.out.println(factorialValue);
	 
}
}


//get the value
// keep the fact value as 1 else it will be 0