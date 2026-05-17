package stringProgs;

public class RemoveWhiteSpace {

	public static void main(String[] args) {
		String s ="Hi How fine";
		
		//String replacedString = s.replace(" ", "");
		String replacedString = s.replaceAll("\\s+", ""); 
		System.out.println(replacedString);

	}

}
