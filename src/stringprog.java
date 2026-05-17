
public class stringprog {

	
	public static void main(String[] args) {
		
		String newDateString = "Oct 10";
		
		
		System.out.println(newDateString.indexOf('0'));
		System.out.println(newDateString.length());
		
		
		
				if (newDateString.indexOf('0')!=newDateString.length()-1) {
					newDateString=newDateString.replace("0", "");
				}
				
	
		System.out.println(newDateString);
	}
}
