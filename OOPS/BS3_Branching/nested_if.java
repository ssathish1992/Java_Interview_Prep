package BS3_Branching;

import java.util.Scanner;

public class nested_if {

	public static void main(String[] args) 
	{
		int balance=15000;
		int correctpin=1234;
		int pin;
		int amt;
		Scanner scn= new Scanner(System.in);
		System.out.println("welcome to cub bank");
		System.out.println("enter pin");
		pin = scn.nextInt();
	    if(pin==correctpin)
	    {
	    	System.out.println("Wwlcome Mr.Sundharesh ");
	    	System.out.println("enter amount");
	    	amt=scn.nextInt();
	    	if(amt<=balance)
	    	{
	    		System.out.println("amount withdarwn is "+amt);
	    		System.out.println("collect the cash");
	    		balance=balance-amt;
	    		System.out.println("balance is "+balance);
	    	}
	    	else
	    	{
	    		System.out.println("insufficient balance");
	    	}
	    }
	    else
	    {
	    	System.out.println("invalid pin");
	    }
	    System.out.println("thank you");
	}
}
