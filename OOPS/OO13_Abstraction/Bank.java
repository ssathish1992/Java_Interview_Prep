package OO13_Abstraction;

import java.util.Scanner;

import org.omg.Messaging.SyncScopeHelper;

interface Account
{
	public void deposit();
	public void withdraw();
}
class LoanAccount implements Account
{
	public void deposit() 
	{
		System.out.println("depositing in loanAccount");
	}

	public void withdraw() 
	{
		System.out.println("withdrawing in loanAccount");
	}
}
class SavingsAccount implements Account
{
	public void deposit() 
	{
		System.out.println("depositing in SavingsAccount");
	}

	public void withdraw() 
	{
		System.out.println("withdrawing in SavingsAccount");
	}
}
class CurrentAccount implements Account
{
	public void deposit() 
	{
		System.out.println("depositing in CurrentAccount");
	}

	public void withdraw() 
	{
		System.out.println("withdrawing in CurrentAccount");
	}
}
class AccountManager
{
	public static Account CreateAccount(String s)
	{
		Account acc1=null;
		if(s.startsWith("s"))
		{
			acc1 =new SavingsAccount();
		}
		else if(s.startsWith("l"))
		{
			acc1 =new LoanAccount();
		}
		else if(s.startsWith("c"))
		{
			acc1 =new CurrentAccount();
		}
		else
		{
			System.out.println("wrong account number");
		}
		return acc1;
	}
}
public class Bank {
	public static void main(String[] args)
	{		Scanner s=new Scanner(System.in);
		System.out.println("program starts...");
		System.out.println("enter account number");
		String accno=s.next();
		Account acc1=AccountManager.CreateAccount(accno);
		acc1.deposit();
		acc1.withdraw();
		System.out.println("program ends...");
	}

}
