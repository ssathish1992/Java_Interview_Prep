package Mock;
import java.util.Scanner;
public class Abcdcba 
{

	public static void main(String [] args)
	{
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int sp=n/2;
		int al=1;
		//char q=97;
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<sp;j++)
			{
				System.out.print(" ");
			}
			for(int k=0;k<al;k++)
			{
				if(k<=al/2)
				System.out.print((char)(97+k));
				else
					System.out.print((char)(97+al-1-k));
			}
			if(i<n/2)
			{
				sp--;
				al=al+2;
			}
			else
			{
				sp++;
				al=al-2;
			}System.out.println();
		}
	}
}
