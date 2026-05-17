import java.util.HashMap;
import java.util.Map;

public class Practice {
	public static void main(String[] args) 
	{

		String s = "aeiou";

		char[] a = s.toCharArray();
		HashMap m = new HashMap<Character,Integer>();
		
		for(int i=0;i<a.length;i++) {
			int count =0;
		if(a[i]=='a'|a[i]=='e'|a[i]=='i'|a[i]=='o'|a[i]=='u')
		{
		count++;
		m.put(a[i],count);
		
		}
		}
		
		System.out.println(m);
		}
	
	

}
