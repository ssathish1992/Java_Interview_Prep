package BasicJavaProgramsFromYaswanth;

import java.util.Arrays;

public class AnagramCheck {
    public static void main(String[] args) {
        String a = "anil";
        String b = "nail";

        char[] arr1 = a.toLowerCase().toCharArray();
        char[] arr2 = b.toLowerCase().toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if (Arrays.equals(arr1, arr2))
            System.out.println("Anagram");
        else
            System.out.println("Not Anagram");
    }
}