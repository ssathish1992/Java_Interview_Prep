import java.util.HashMap;

public class hMap {
public static void main(String[] args) {
	

	
	HashMap<String, HashMap<String, Integer>> main = new HashMap<String, HashMap<String, Integer>>();
	HashMap<String, Integer> sub1 = new HashMap<String, Integer>();
	HashMap<String, Integer> sub2 = new HashMap<String, Integer>();
	
	main.put("Fruit", sub1);
	
	
	sub1.put("apple", 10);
	sub1.put("orange", 8);
	sub1.put("mango", 24);
	
	
	main.put("Vegetable", sub2);
	sub2.put("onion", 21);
	sub2.put("carrot", 18);
	sub2.put("tamato", 20);
	
	
	
	
	
	System.out.println(main.get("Fruit").get("orange"));
	
	
	

	
	



	


	
        
        
        
        
        
        
        
	
}
	
}
