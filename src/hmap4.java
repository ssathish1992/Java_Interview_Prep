import java.util.HashMap;

public class hmap4 {

	public static void main(String[] args) {
		
		HashMap<String, Integer> sub = new HashMap<>();
		sub.put("Maria Anders", 10);
		sub.put("Francisco Chang", 25);
		sub.put("Helen Bennett", 13);
		sub.put("Yoshi Tannamuri",22);
		
		
		HashMap<String, HashMap<String, Integer>> main = new HashMap<>();
	
	
	main.put("Google", sub);
	main.put("Meta", sub);
	main.put("Island Trading", sub);
	main.put("Microsoft", sub);
	
	
	
System.out.println(	main.get("Google").get("Maria Anders"));

	
	
	
	}
	
}
