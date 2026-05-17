import java.util.Iterator;

public class Fibonacciseries {

	public static void main(String[] args) {
		int n1 =0;
		int n2 = 1;
		int sum=0;
		int n=10;
		
		System.out.println(n1);
		
		for(int i=0;n>=i;i++)
		{
			sum=n1+n2;
			n1=n2;
			n2=sum;
			System.out.println(sum);
		}
		

	}

}
