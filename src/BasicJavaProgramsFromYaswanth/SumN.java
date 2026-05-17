package BasicJavaProgramsFromYaswanth;

public class SumN {
    public static void main(String[] args) {
        int sum = 0, n = 100;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("Sum = " + sum);
    }
}