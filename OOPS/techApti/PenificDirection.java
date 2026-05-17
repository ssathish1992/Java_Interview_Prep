package techApti;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Scanner;

public class PenificDirection {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter Paral of Mesham");
		int Mesham = s.nextInt();

		System.out.println("Enter Paral of Rishabam");
		int Rishabam = s.nextInt();

		System.out.println("Enter Paral of Mithunam");
		int Mithunam = s.nextInt();

		System.out.println("Enter Paral of Kadagam");
		int Kadagam = s.nextInt();

		System.out.println("Enter Paral of Simmam");
		int Simmam = s.nextInt();

		System.out.println("Enter Paral of Kanni");
		int Kanni = s.nextInt();

		System.out.println("Enter Paral of Thulam");
		int Thulam = s.nextInt();

		System.out.println("Enter Paral of Viruchigam");
		int Viruchigam = s.nextInt();

		System.out.println("Enter Paral of Thanusu");
		int Thanusu = s.nextInt();

		System.out.println("Enter Paral of Maharam");
		int Maharam = s.nextInt();

		System.out.println("Enter Paral of Kumbam");
		int Kumbam = s.nextInt();

		System.out.println("Enter Paral of Meenam");
		int Meenam = s.nextInt();

		int Kizakku = Mesham + Simmam + Thanusu;
		int Therkku = Rishabam + Kanni + Maharam;
		int Merkku = Mithunam + Thulam + Kumbam;
		int Vadakku = Kadagam + Viruchigam + Meenam;

		System.out.println("Kizakku" + Kizakku);
		System.out.println("Merkku" + Merkku);
		System.out.println("Therkku" + Therkku);
		System.out.println("Vadakku" + Vadakku);

		if (Kizakku > Merkku & Kizakku > Therkku & Kizakku > Vadakku) {

			System.out.println("KIZAKKU is Good " + Kizakku);

		} else if (Merkku > Therkku & Merkku > Vadakku) {
			System.out.println("MERKKU is Good " + Merkku);
		} else if (Therkku > Vadakku) {
			System.out.println("THERKKU is Good " + Therkku);
		} else {
			System.out.println("VADAKKU is Good " + Vadakku);
		}

		/*
		 * 
		 * 
		 * int a[]=new int[4];
		 * 
		 * a[0]=Kizakku; a[1]=Merkku; a[2]=Therkku; a[3]=Vadakku;
		 * 
		 * 
		 * Arrays.sort(a);
		 * 
		 * for (int i = 0; i < a.length; i++) {
		 * 
		 * 
		 * 
		 * }
		 * 
		 */

	}

}
