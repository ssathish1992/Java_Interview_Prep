
public class Practice1 {
	public static void main(String[] args) {

		int n1 = 0;
		int n2 = 1;

		System.out.println(1);
		int n = 10;
		for (int i = 0; i <= n; i++) {
			int n3 = n1 + n2;
			n1 = n2;
			n2 = n3;

			System.out.println(n3);

		}
	}
}
