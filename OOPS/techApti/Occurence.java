package techApti;

import java.util.Scanner;
public class Occurence 
{

	public static void main(String[] args) 
	{		Scanner s=new Scanner(System.in);
		int c[] = new int[7];
		for(int i=0;i<c.length;i++)
		{
			c[i]=s.nextInt();
		}
		for(int i=0;i<c.length;i++)
		{
			for(int j=i+1;j<c.length;j++)
			{
				if(c[i]>c[j])
				{
					int t=c[i];
					c[i]=c[j];
					c[j]=t;
				}
			}
		}
		for(int i=0;i<c.length;i++)
		{
			System.out.println(c[i]);
		}	
		int t=(int)0.0;
		for(int i = 0; i < c.length; i++)
		{
			int count=1;
			if(t!=c[i])
			{
				
				for (int j = i+1; j < c.length; j++)			
			     {
					
			       if(c[i]==c[j])
			        {
				      t=c[i];
				      count++;
				      if(t!=c[j])
				      System.out.println("{"+t+","+count+"}");
			        }
			       else  
			        {
			    	   System.out.println("{"+c[j]+","+count+"}");
			    	   break;
			        }
			     }
			}
	}
	}
}

