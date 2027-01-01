package com.revision.oops.encapsulation;
class SBIAccount
{
	private int PIN=5555;
	private double balance;
	SBIAccount(double balance)
	{
		this.balance=balance;
	}
	
	public double checkBalance(int enterPIN) 
	{
		if(enterPIN==PIN)
		{
			System.out.println("Remaining Balance: ₹"+balance);
			return balance;
			
		}
		else
		{
			System.err.println("Invalid PIN");
		}
		return -1;
	}
	public void deposit(double amount) 
	{
		if(amount>0)
		{
			balance+=amount;
			System.out.println("Deposited amount: ₹"+amount);
		}
		else
		{
			System.err.println("Invalid Amount.");
		}
	}
	public void withdraw(double amount,int enterPIN) 
	{
		if(amount > 0 && amount<=balance && enterPIN==PIN)
		{
			balance-=amount;
			System.out.println("Withdrwal amount: ₹"+amount);
		}
		else
		{
			System.err.println("Invalid Amount"+" OR "+"Invalid PIN");
		}
	}
	
}

public class Driver {

	public static void main(String[] args) {
		SBIAccount Aman=new SBIAccount(2500000);
		Aman.deposit(125000);
		Aman.withdraw(11000, 5555);
		Aman.checkBalance(5555);
		

	}

}
