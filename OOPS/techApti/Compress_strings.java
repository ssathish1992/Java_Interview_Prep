package techApti;

import java.util.Scanner;
public class Compress_strings 
{
	public static String expandStringNumbers(String s)
	{
		String s2="";		
		char c[]=s.toCharArray();
		for(int i = 0; i < c.length; i++)
		{
			int f=0; int l=0;
		  if((c[i]=='.'))
		  {
			    if(c[i+1]=='.')
			   {
				    if(i>=2&&c[i-2]!=',')
				      {
				         f=((c[i-2]-48)*10)+c[i-1]-48;
				         l=((c[i+2]-48)*10)+c[i+3]-48;
				      }
				    else if(i<c.length&&c[i+2]!=',')
				      {
				         f=c[i-1]-48;
			             l=((c[i+2]-48)*10)+c[i+3]-48;
				      }	
				    else
				      {
					  f=c[i-1]-48;
				      l=c[i+2]-48;
				      }
				        for(int j=f+1;j<l;j++)
					       {
				        	     if(j==l-1)
							     s2=s2+","+j+",";
							     else
							     s2=s2+","+j;
					       }
				 }
			 }
		  else
		  {
			  s2=s2+c[i];
		  }
		}return s2;
	}
	public static String expandString(String s)
	{
		String s2="";		
		char c[]=s.toCharArray();
		for(int i = 0; i < c.length; i++)
		{
		   if(c[i]>=48&&c[i]<=57)
		   {
			   int n=c[i]-48;
			   for(int j=0;j<n-1;j++)
			   {
				   s2=s2+c[i+1];
			   }
		    }
		   else
		   {
		      s2=s2+c[i];
		   }
		}return s2;
	}
	public static String compressString(String s)
	{
		String s2="";		
		char c[]=s.toCharArray();
		char t=' ';
		for(int i = 0; i < c.length; i++)
		{
			int count=1;
			if(i==c.length-1&&c[i]!=c[i-1]){s2=s2+c[i]+count;}
			if(t!=c[i])
			{
				for (int j = i+1; j < c.length; j++)			
			     {
			       if(c[i]==c[j])
			        {
				      t=c[i];
				      count++;
				      if(j==c.length-1)
				      {
				    	  s2=s2+t+count;
				      }
			        }
			       else  
			        {
			    	   s2=s2+c[i]+count;
			        	break;
			        }
			     }
			}
		}return s2;
	}
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("enter string to compress");
		String s1=s.next();
		String sout1=compressString(s1);
		System.out.println(sout1);
		System.out.println("enter string to expand");
		String s2=s.next();
		String sout2=expandString(s2);
		System.out.println(sout2);
		System.out.println("enter numbers to expand");
		String s3=s.next();
		String sout3=expandStringNumbers(s3);
		System.out.println(sout3);
	}

}
