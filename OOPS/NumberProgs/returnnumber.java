package NumberProgs;

public class returnnumber {

	public int methodA(int a) {
		int b = 0;
		for (int i = 0; i <= a; i++) {
			b = i;
		}
		return b;

	}

	public static void main(String[] args) {

		returnnumber r = new returnnumber();
		int d = r.methodA(4);
		System.out.println(d);

	}

}
