package BasicJavaProgramsFromYaswanth;

public class ArrayOps_Max_Sum_Sort {
	public static void main(String[] args) {
        int[] arr = {43, 66, 89, 12, 4};

        int sum = 0, max = arr[0];

        for (int num : arr) {
            sum += num;
            if (num > max) max = num;
        }

        Arrays.sort(arr);

        System.out.println("Sum=" + sum);
        System.out.println("Max=" + max);
        System.out.println("Sorted=" + Arrays.toString(arr));
    }
}
