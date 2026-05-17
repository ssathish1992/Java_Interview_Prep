package techApti;


public class trycatch {

	public static void main(String[] args) {
		
		
		try 

		{ 

		    int x = 0; 

		    int y = 5 / x; 

		} 

		catch (ArithmeticException ae) 

		{

		    System.out.println(" Arithmetic Exception"); 

		} 

		System.out.println("finished");
		
		catch (Exception e){

		    System.out.println("Exception"); 

		} 


		
		
	}
}
