import java.util.HashMap;
import java.util.Scanner;

public class My_WordsCount {

	public static void main(String[] args) {

		System.out.println("Enter the String");

		//Scanner s = new Scanner(System.in);

		//String str = s.next();
		
		
		String str ="sathish is";
		String[] split = str.split(" ");

		HashMap<String, Integer> Hmap = new HashMap<String, Integer>();

		for (int i = 0; i < split.length; i++) {

			if ((Hmap.containsKey(split[i]))) {
				int count = Hmap.get(split[i]);

				Hmap.put(split[i], count + 1);

			} else {

				Hmap.put(split[i], 1);

			}

		}

		System.out.println(Hmap);

	}

}
