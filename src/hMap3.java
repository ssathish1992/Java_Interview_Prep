import java.util.HashMap;

public class hMap3 {
public static void main(String[] args) {

	
HashMap<String, String> sub = new HashMap<>();
sub.put("555-1234", "sally@calpoly.edu");
sub.put("555-5678", "steve@calpoly.edu");
sub.put("555-9012", "kathy@calpoly.edu");

HashMap<String, HashMap<String, String>> name = new HashMap<>();
name.put("Dr. Sally", sub);
name.put("Dr. Steve", sub);
name.put("Dr. Kathy", sub);


System.out.println(name.get("Dr. Sally"));

//System.out.println(name.get("Dr. Sally").get("555-1234"));
	
	
	

	
	



	


	
        
        
        
        
        
        
        
	
}
	
}
