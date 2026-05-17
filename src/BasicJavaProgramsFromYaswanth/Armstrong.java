package BasicJavaProgramsFromYaswanth;

public class Armstrong {
    public static void main(String[] args) {
        int num = 153, temp = num, sum = 0;

        while (num > 0) {
            int r = num % 10;
            sum += r * r * r;
            num /= 10;
        }

        if (temp == sum)
            System.out.println("Armstrong");
        else
            System.out.println("Not Armstrong");
    }
}