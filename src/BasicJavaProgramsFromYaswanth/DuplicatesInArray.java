package BasicJavaProgramsFromYaswanth;

import java.util.Arrays;

public class DuplicatesInArray {
    public static void main(String[] args) {
        int[] arr = {10,40,20,10,30,50,70,60,70,50,40};

        Arrays.sort(arr);

        System.out.println("Duplicate elements:");
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
