package BasicJavaProgramsFromYaswanth;

public class VowelConsonant {
    public static void main(String[] args) {
        String str = "This is very simple way to convey my Apologize".toLowerCase();

        int v = 0, c = 0;

        for (char ch : str.toCharArray()) {
            if ("aeiou".indexOf(ch) != -1) v++;
            else if (ch >= 'a' && ch <= 'z') c++;
        }

        System.out.println("Vowels: " + v);
        System.out.println("Consonants: " + c);
    }
}