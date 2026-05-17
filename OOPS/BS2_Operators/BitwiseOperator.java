package BS2_Operators;

public class BitwiseOperator {

	public static void main(String[] args) 
	{

		System.out.println("program starts..");
		
		System.out.println("7&1 -> "+(7&1));//check by binary digit & operation
		//		   4 2 1
		//for 7 -> 1 1 1
		//for 1 -> 0 0 1 (&)-> if ->both bit==1 ->1 else ->0
		
		//so    -> 0 0 1 == 1;
		
		System.out.println("6&2 -> "+(6&2));//check by binary digit & operation
		//	       4 2 1
		//for 6 -> 1 1 0
		//for 2 -> 0 1 0 (&)-> if ->both bit==1 ->1 else ->0
		
		//so    -> 0 1 0 == 2;
		
		System.out.println("7|1 -> "+(7|1));//check by binary digit & operation
		//		   4 2 1
		//for 7 -> 1 1 1
		//for 1 -> 0 0 1 (|)-> if ->anyone bit==1 ->1 else ->0
		
		//so    -> 1 1 1 == 7;
		
		System.out.println("6|2 -> "+(6|2));//check by binary digit & operation
		//	       4 2 1
		//for 6 -> 1 1 0
		//for 2 -> 0 1 0 (|)-> if ->anyone bit==1 ->1 else ->0
		
		//so    -> 1 1 0 == 6;
		
		System.out.println("7^1 -> "+(7^1));//check by binary digit & operation
		//		   4 2 1
		//for 7 -> 1 1 1
		//for 1 -> 0 0 1 (^)-> if both bit are differnt ->1 else -> 0
		
		//so    -> 1 1 0 == 1;
		
		System.out.println("6^2 -> "+(6^2));//check by binary digit & operation
		//	       4 2 1
		//for 6 -> 1 1 0
		//for 2 -> 0 1 0 (^)-> if both bit are differnt ->1 else -> 0
		
		//so    -> 1 0 0 == 2;


		
		System.out.println("program ends..");

		
	}

}
