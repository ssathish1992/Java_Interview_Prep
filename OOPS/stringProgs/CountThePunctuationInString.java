package stringProgs;

public class CountThePunctuationInString {

	public static void main(String[] args) {
		String str = "!@#sad";
		
		int n = str.length();
		
		int count=0;
		
		for (int i = 0; i < n; i++) {
			
			
			if(str.charAt(i) == '!' || str.charAt(i) == ',' || str.charAt(i) == ';' || str.charAt(i) == '.' ||  str.charAt(i) == '?' || str.charAt(i) == '-' ||    
					str.charAt(i) == '\'' || str.charAt(i) == '\"' || str.charAt(i) == ':'){
				count=count+1;
				
			}
			
			
		}

			
		
		System.out.println("Total Number of Punctuation in give strings are "+count);
		
	}

}
