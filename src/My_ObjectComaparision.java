
public class My_ObjectComaparision {

	
	public static void main(String[] args) {
		
		My_ObjectComaparision myobj1 = new My_ObjectComaparision();
		
		//My_ObjectComaparision myobj2 = new My_ObjectComaparision();
		My_ObjectComaparision myobj2= myobj1;
		
		System.out.println(myobj1);
		System.out.println(myobj2);
		
		
		
		System.out.println("==  "+(myobj1==myobj2));
		System.out.println("Equals   "+(myobj1==myobj2));
	}
}
