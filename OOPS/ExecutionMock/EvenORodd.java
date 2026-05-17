package ExecutionMock;
import java.util.Scanner;

public class EvenORodd {

	public static void main(String[] args) {
		Scanner s= new Scanner(System.in);
		System.out.println("enter the number ");
		int num=s.nextInt();
		int r=num&1;
		if(r==1)
			System.out.println("odd number");
		else
			System.out.println("even number");

	}

}
