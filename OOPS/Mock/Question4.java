package Mock;
import java.util.Scanner;

public class Question4
{

	public static void main(String [] args)
	{
		Scanner s=new Scanner(System.in);
		int m=s.nextInt();
		int a[]=new int[m];
		for(int i=0;i<m;i++)
		{
			a[i]=s.nextInt();
		}
		int b[]=new int[m];
		for(int i=0;i<m;i++)
		{
			b[i]=s.nextInt();
		}
		int c[]=new int[2*m];
		int j=0;int k=0;
		for(int i=0;i<2*m;i++)
		{
			if(i%2==0)
			{c[i]=a[j];j++;}
			else
			{c[i]=b[k];k++;}
		}
		for(int i=0;i<2*m;i++)
		{
			System.out.print(c[i]);
		}

	}
}
