
public class ReverseAStringOptimizedStringBuilder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "saathish";
		
		StringBuilder rev = new StringBuilder(str).reverse();
		
		System.out.println(rev);
		
		
		
	}

}

/*

⏱ Time Complexity
O(n)
🎯 Interview Smart Line
	“StringBuilder is mutable, so avoids repeated object creation.”


*/