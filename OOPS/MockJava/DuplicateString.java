package MockJava;
import java.util.Scanner;

public class DuplicateString 
{
	public static char [] compressString(char a[])
	{
		int n=a.length;
		for(int i=0;i<n;i++)
		{
			int count=1;
			for(int j=i+1;j<n;j++)
			{
				if(a[i]==a[j])
				{
					count++;
					int k=j;
					while(k<n-1)
					{
						a[k]=a[k+1];
						k++;
					}
					j--;
					n--;
					
				}
			}
			
			System.out.println(a[i]+" ocurred"+count+" times");
			
		}
		return a;
		
	}

	public static void main(String[] args) 
	{

		Scanner s=new Scanner(System.in);
        String s1=s.next();
        char a[]=s1.toCharArray();  
        compressString(a);        
	}

}
