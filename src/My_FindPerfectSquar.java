import java.util.Scanner;

public class My_FindPerfectSquar {

    public static void main(String[] args) {

        System.out.println("Enter the Number:");

        Scanner s = new Scanner(System.in);

        long n = s.nextLong();   // Integer input is better for perfect square check

        long sqrt = (long) Math.sqrt(n);

        if (sqrt * sqrt == n) {
            System.out.println("Given Number is Perfect Square");
        } else {
            System.out.println("Given Number is Not a Perfect Square");
        }

        s.close();
    }
}