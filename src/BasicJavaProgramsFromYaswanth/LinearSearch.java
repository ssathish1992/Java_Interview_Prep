package BasicJavaProgramsFromYaswanth;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {20,32,94,76,89,65,34,2,4,98};
        int search = 65;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == search) {
                System.out.println("Found at index: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Not Found");
        }
    }
}