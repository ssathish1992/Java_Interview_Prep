package Assignment;

public class Array_largenumber 
{
	public static void main(String[] args)
	{
		int[] a=new int[7];
		a[0]=1;
		a[1]=2;
		a[2]=3;
		a[3]=4;
		a[4]=5;
		a[5]=6;
		a[6]=7;
		int size=a.length;
		
		for(int index=0;index<size; index++)
		{
			//boolean greater=true;
			//int i=index++;
			for(int index2=1; index2<size; index2++)
			{
				//System.out.println(index);
				if(a[index]<a[index2])
				{
				    //greater= false;
					break;
				
				}index2++;
				
			}
			
		}
		
	}
}
