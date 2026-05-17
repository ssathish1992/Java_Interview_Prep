import java.util.Scanner;

public class My_FibinosisiSeries {

public static void main(String[] args) {
	int n1=0;
	int n2=1;
	int sum=0;
	 
	System.out.println("Enter the Limit");
	
	
	Scanner s = new Scanner(System.in);
	int limit = s.nextInt();
	
	System.out.println(n1);
	
	for(int i=1;i<=limit;i++)
	{
		sum=n1+n2;
		n1=n2;
		n2=sum;
		
		System.out.println(sum);
	}
	
	
	

	
	
}
	
	
}
