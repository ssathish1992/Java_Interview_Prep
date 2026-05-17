package stringProgs;

public class Try {
	public static void main(String[] args) {
 
		
		String s ="Stringssswewe";
		char[] ca = s.toCharArray();
		
		int count =0;
		for (int i = 0; i < s.length(); i++) {
			
			for (int k = i+1; k < s.length(); k++) {
				
		
			
			if(ca[i]==ca[k]) 
			{
				
				count++;
				
				System.out.println(ca[k]);
			
			}
			
			
			
		}
			
			
		}

		System.out.println(count);
		
	}

}

/*
 * 
 * String s = "w3e3e"; char[] a = s.toCharArray();
 * 
 * char[] name = new char[s.length()]; char[] number = new char[s.length()]; int
 * x = 0; int y = 0; for (int i = 0; i < s.length(); i++) {
 * 
 * if (a[i] >= 'a' && a[i] <= 'z') {
 * 
 * // System.out.println(a[i] + " This is char"); name[x] = a[i]; x++;
 * //System.out.println("Chars in given String      " + name);
 * 
 * }
 * 
 * else { number[y] = a[i]; y++;
 * //System.out.println("numbers in given String     " + number); } }
 * 
 * System.out.println("Chars in given String " + name);
 * System.out.println("numbers in given String " + number);
 * 
 */


/*

int a = 'a';

char n = 97;

System.out.println(a);
System.out.println(n);


*/