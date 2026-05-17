//find given number is prime or not
package Programming_appttitude;

import java.util.Scanner;
public class A3_prime_number
{
	public static void main(String[] args)
	{
      Scanner s=new Scanner(System.in);
      System.out.println("enter a number");
	  int n=s.nextInt();
	  int temp=n;
	  int i=2;
	  while(i<=n/2)
	   {
	     if(n%i==0)
	     {
     		 break;
	     }
	     i++;
	   }
	
	  if(i>n/2)
	  {
		  System.out.println("it is  a prime");
	  }
	  else
	  {
		  System.out.println("it is  not a prime");
	  }
	
	}
}
