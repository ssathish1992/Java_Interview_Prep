package ArrayPractice;

public class removeDuplicate {

	
	
	
	public static void main(String[] args) {
		
		int[] ar = new int[] { 1,2,3,4,4,4,5};
		
	/*	System.out.println(ar);
		
		for (int i = 0; i < ar.length; i++) {
			System.out.println(ar[i]);
		}
		
		
		*/
		
		
		int[] temp = new int[ar.length];
		
		int rp=0;
		
		temp[rp]=ar[0];
		
		for (int i = 0; i < ar.length; i++) {
			
			if(temp[rp]!=ar[i])
				rp++;
			
			temp[rp]=ar[i];
		}
		
		
		
		for (int j = 0; j < temp.length; j++) {
			System.out.println(temp[j]);
		}
		
		
	}
}
