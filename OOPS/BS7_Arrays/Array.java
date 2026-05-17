package BS7_Arrays;

public class Array 
{
	public static void main(String [] args)
	{
	//datatype [] varible = new datatype [size] //new create memory in runtime
		int    [] a1      = new   int     [5];  //array should have a size
		a1[0]=100;//index starts from 0
		a1[1]=200;
		a1[2]=300;
		a1[3]=400;
		a1[4]=500;//only we can store untill the size given while decalre the array
		
		int size=a1.length;
		for (int index=0; index<size; index++)
		{
			System.out.println("a1["+index+"] -> "+a1[index]);
		}
	}
}
