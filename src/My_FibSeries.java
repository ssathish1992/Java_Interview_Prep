import java.util.Iterator;

public class My_FibSeries {

	public static void main(String[] args) {

		int n1 = 0;
		int n2 = 1;
		int n = 10;

		
		System.out.println(n1);
		for (int i = 1; i<=n; i++) {

			int n3 = n1+n2;
			n1=n2;
			n2=n3;
			
			System.out.println(n3);
			
			
		}
	}
}
