package techApti;

import java.util.Scanner;

public class TimeAndWork 
{
	public static void main(String[] args)
	{

		Scanner s=new Scanner(System.in);
		System.out.println("how many days work a can do piece of work");
		double adays=s.nextInt();
		System.out.println("how many days work b can do piece of work");
		double bdays=s.nextInt();
		System.out.println("how many days work c can do piece of work");
		double cdays=s.nextInt();
		
		double totWork=adays*bdays*cdays;
		double apdaywk=bdays*cdays;
		double bpdaywk=adays*cdays;
		double cpdaywk=adays*bdays;
		
		System.out.println("who are working 1st day");
		String s1=s.next();
		double perdaywrkab=0;
		double perdaywrkac=0;
		double perdaywrkbc=0;
		double perdaywrkabc=0;
		double n=s1.length()-1;
		if(n>2)
		{
			perdaywrkabc=(apdaywk+bpdaywk+cpdaywk);
			double totdays=totWork/perdaywrkabc;
			System.out.println("work done in"+totdays+" days");
		}
		else if(n==2)
		{
		          if(s1.charAt(0)=='a'&&s1.charAt(2)=='b')
		           {
		          	 perdaywrkab=apdaywk+bpdaywk;
		           }
		     
		           else if(s1.charAt(0)=='a'&&s1.charAt(2)=='c')
		           {
		         	 perdaywrkac=apdaywk+cpdaywk;
		           }
		     
		          else if(s1.charAt(0)=='b'&&s1.charAt(2)=='c')
		          {
			         perdaywrkbc=bpdaywk+cpdaywk;
		          }		  
		      System.out.println("who are working 2nd day");
		      String s2=s.next();
		     if(s2.length()==3)
		       if(s2.charAt(0)=='a'&&s2.charAt(2)=='b')
		        {
			       perdaywrkab=apdaywk+bpdaywk;
		        }
		       else if(s2.charAt(0)=='a'&&s2.charAt(2)=='c')
		        {
		    	   System.out.println("enter ac");
		        	 perdaywrkac=apdaywk+cpdaywk;
		        }
		       else if(s2.charAt(0)=='b'&&s2.charAt(2)=='c')
		         {
		         	 perdaywrkbc=bpdaywk+cpdaywk;
		         }	
		     double totdays=(totWork/(perdaywrkab+perdaywrkac+perdaywrkbc))*2;
				System.out.println("work done in "+totdays+" days");
		}
		

		
	}

}
