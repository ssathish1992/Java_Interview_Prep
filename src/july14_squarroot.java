
import java.util.Scanner;

public class july14_squarroot {
	public static void main(String[] args) {

		System.out.println("Enter a number");
		Scanner s = new Scanner(System.in);
		int number = s.nextInt();

		double squarrootOfGivenNumber = Math.sqrt(number);

		System.out.println("squarrootOfGivenNumber - - > " + squarrootOfGivenNumber);

	}

}