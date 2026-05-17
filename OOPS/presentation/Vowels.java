package presentation;

import java.util.Scanner;

public class Vowels
{
	public static void main(String[] args)

{

         Scanner s=new Scanner(System.in);
         System.out.println("enter the string");
         String n=s.next();
         char c1[]=n.toCharArray();
         for(int i=0;i<c1.length;i++)
         {
        	// System.out.println(c1[i]);
         }
         String s1="";
         for(int i=0;i<c1.length;i++)
         {
        	 if(c1[i]==65)     //||69||101||73||105||78||110||84||116)a
        	 {
        		 
        	 }
        	 else if(c1[i]==(97))     //||69||101||73||105||78||110||84||116)
        	 {
        		 
        	 }
        	 else if(c1[i]==(69))     //||69||101||73||105||78||110||84||116)e
        	 {
        		 
        	 }
        	 else if(c1[i]==(101))     //||69||101||73||105||78||110||84||116)
        	 {
        		 
        	 }
        	 else	 if(c1[i]==(73))     //||69||101||73||105||78||110||84||116)i
        	 {
        		 
        	 }
        	 else	 if(c1[i]==(105))     //||69||101||73||105||78||110||84||116)
        	 {
        		 
        	 }
        	 else if(c1[i]==(79))     //||69||101||73||105||78||110||84||116)o
        	 {
        		 
        	 }
        	 else if(c1[i]==(111))     //||69||101||73||105||78||110||84||116)
        	 {
        		 
        	 }
        	 else if(c1[i]==(85))     //||69||101||73||105||78||110||84||116)u
        	 {
        		 
        	 }
        	 else if(c1[i]==(117))     //||69||101||73||105||78||110||84||116)
        	 {
        		 
        	 }
        	 else if(c1[i]==160)
        	 {
        		 s1=s1+c1[i];
        	 }
        	 else 
        	 {
        		 s1=s1+c1[i];
        	 }

    }
        System.out.println(s1);

}
}
