package BasicJavaProgramsFromYaswanth;

public class CharCount {
    public static void main(String[] args) {
        String str = "I Am Sorry";
        int count = 0;

        for (char c : str.toCharArray()) {
            if (c != ' ') count++;
        }

        System.out.println("Count: " + count);
    }
}