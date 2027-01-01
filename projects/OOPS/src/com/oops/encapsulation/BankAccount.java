/* .The balance variable is private,so no one can modify it directly.
 * .Instead,we use getter(getBalance())to access it securely.
 * .The deposit() and withDraw() methods control access,ensuring valid operations.
 * .This ensures data inregrity and security,similiar to how banks restrict direct account balance
 * -modifications.*/
package com.oops.encapsulation;

public class BankAccount {
	
	private double balance;// private data
	
	BankAccount (double _balance)// Constructor to set initial balance
	{
		this.balance=_balance;
	}
	public double getBalance()// getter method to view balance.
	{
		return balance;
	}
		public void deposit(double amount)
		{
			if(amount > 0)
			{
				balance=balance+amount;
				System.out.println("Deposited Amount is :Rs."+amount);
				
			}
			else
			{
				System.err.println("Invalid Amount!");
			}
			
		}
		public void withdraw(double amount)
		{
			if(amount>0 && amount<=balance)
			{
				balance = balance-amount;
				System.out.println("Withdrwal Amount is :Rs."+amount);
			}
			else
			{
				System.err.println("Invalid Amount!");
			}
		}

	public static void main(String[] args) {
		
		BankAccount acc1=new BankAccount(695000.456);
		acc1.deposit(120000);
		acc1.withdraw(18500);
		System.out.println("\nFinal Balance :Rs."+acc1.getBalance());
	}

}
