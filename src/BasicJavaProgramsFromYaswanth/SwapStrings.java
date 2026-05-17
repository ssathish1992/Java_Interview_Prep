package BasicJavaProgramsFromYaswanth;

public class SwapStrings {
    public static void main(String[] args) {
        String a = "Anil";
        String b = "Kumar";

        a = a + b;
        b = a.substring(0, a.length() - b.length());
        a = a.substring(b.length());

        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}