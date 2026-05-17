package BasicJavaProgramsFromYaswanth;

import java.util.Arrays;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {21,45,3,1,2,6,56,7,68,34};
        int search = 45;

        Arrays.sort(arr);

        int first = 0, last = arr.length - 1;
        boolean found = false;

        while (first <= last) {
            int mid = (first + last) / 2;

            if (arr[mid] == search) {
                System.out.println("Found at index: " + mid);
                found = true;
                break;
            } else if (arr[mid] < search) {
                first = mid + 1;
            } else {
                last = mid - 1;
            }
        }

        if (!found) {
            System.out.println("Not Found");
        }
    }
}