package techApti;



public class CompoundIntrest {
	
	
public static void main(String[] args) {
	
	int Total=1000;
	int intit = 1000;
	int n = 7;
	int years = 5;
	int months=years*12;
	int Sum=0;
	int diff;
	
	int normal=0;
	for (int i = 1; i <=years; i++) {
		
		
		Sum = Total+(Total*n/100);
		
		System.out.println("Total with Intrest   "+Sum);
		
		Total = Sum;
		
		
		
	}
	
	
	normal=months*intit;
	
	System.out.println("normal"+normal);
	
	
	diff=(intit*months)-Sum;
	
	System.out.println(diff);
	
	
	
}


}
