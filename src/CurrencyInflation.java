import java.util.Scanner;

public class CurrencyInflation {

	public static void main(String[] args) {

		int years = 15;
		double amount = 1000;
		double initialamount=amount;
		double inflationRate = 1.07;
		double sum = 0;

		for (int i = 1; i <= years; i++) {

			sum = amount * inflationRate;
			System.out.println(sum);
			amount = sum;
		}

		System.out.println("New Rate is = " + sum);
		
		
		
		
		double percent = ((sum-initialamount)/initialamount)*100;
		
		System.out.println("Percentage is  - "+percent);
	}
	
	

}
