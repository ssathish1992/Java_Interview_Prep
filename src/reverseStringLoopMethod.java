
public class reverseStringLoopMethod {

	public static void main(String[] args) {

		String str = "Sathish";
		String rev = "";
		for (int i = str.length() - 1; i >= 0; i--) {
		    rev += str.charAt(i);
		}
		System.out.println(rev);
		

	}

}


/*
***🧠 Explanation***
• Start from last index
• Append characters in reverse order
• Build new string
***⏱ Time Complexity***
O(n²) → because String is immutable (creates new object every time)
**🎯 Interview Smart Line***
“This works, but inefficient due to String immutability. Prefer StringBuilder for O(n).”

*/