import java.util.HashMap;

public class hMap2 {
public static void main(String[] args) {

	
	//<String, HashMap<String, Integer>> main = new HashMap<String, HashMap<String, Integer>>();
	HashMap<String, Integer> fruit = new HashMap<String, Integer>();
	//HashMap<String, Integer> sub2 = new HashMap<String, Integer>();
	
	fruit.put("apple", 10);
	fruit.put("orange", 8);
	fruit.put("mango", 24);
	
	
	HashMap<String, HashMap<String, Integer>> Category = new HashMap<String, HashMap<String, Integer>>();
	
	
	
	Category.put("Fruit", fruit);
	//vegetable.put("onion", 21);
	//vegetable.put("carrot", 18);
	//vegetable.put("tamato", 20);
	
	
	
	
	
	System.out.println(Category.get("Fruit").get("orange"));
	
	
	

	
	



	


	
        
        
        
        
        
        
        
	
}
	
}
