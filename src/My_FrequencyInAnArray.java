import java.util.Scanner;

public class My_FrequencyInAnArray {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		System.out.println("Enter the Size of the Single array");
		int limit = s.nextInt();

		int[] a = new int[limit];

		for (int i = 0; i < limit; i++) {
			System.out.println("Enter the Element");
			a[i] = s.nextInt();
		}

		int[] fr = new int[a.length];
		int visited = -1;
		for (int j = 0; j < a.length; j++) {

			int count = 1;

			for (int k = j + 1; k < a.length; k++) {

				if (a[j] == a[k]) {
					count++;

					fr[k] = visited;

				}

			}

			if (!(fr[j] == visited)) {
				fr[j] = count;
			}

		}

		for (int i = 0; i < a.length; i++) {

			if (fr[i] != visited) {

				System.out.println(a[i] + "----" + fr[i]);
			}
		}

	}

}

/*
 * 
 * STEP 1: START STEP 2: INITIALIZE arr[] ={1, 2, 8, 3, 2, 2, 2, 5, 1 }. STEP 3:
 * CREATE fr[] of arr[] length. STEP 4: SET visited = -1. STEP 5: REPEAT STEP 6
 * to STEP 9 for(i=0;i<arr.length;i++) STEP 6: SET count = 1 STEP 7: REPEAT STEP
 * 8 for(j=i+1;j<arr.length;j++) STEP 8: if(arr[i]==arr[j]) then count++ fr[j]
 * =visited STEP 9: if(fr[i]!=visited) then fr[i]=count STEP 10: PRINT
 * "------------" STEP 11: PRINT "Element | Frequency" STEP 12: PRINT
 * "-------------" STEP 13: REPEAT STEP 14 for(i=0;i<fr.length;i++) STEP 14:
 * if(fr[i]!=visited) then PRINT arr[i] and fr[i] STEP 15: PRINT "-------------"
 * STEP 16: END
 * 
 */