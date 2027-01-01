package com.revision.inheritance;
class Account
{
	private double balance;
	public Account(double balance) 
	{
		this.balance=balance;
	}
	public void deposit(double amount) {
	    if (amount > 0) {
	        balance += amount;
	    }
	}
	 public double getBalance() 
	    {
	        return balance;
	    }

	    public void showBalance() 
	    {
	        System.out.println("Available Balance is: ₹" + balance);
	    }
}

class SavingAccount extends Account
{
	double interestRate;
	public SavingAccount(double interestRate) 
	{
		super(250000);
		this.interestRate=interestRate;
		
	}
	
	public void calculateInterest()
	{
		double interest=(getBalance()*interestRate)/100;
		System.out.println("Interest Earned:₹"+interest);
         deposit(interest);
         System.out.println("New Balance:₹"+getBalance());
	}
}
public class Driver {

	public static void main(String[] args) {
		SavingAccount acc = new SavingAccount(4);
		acc.showBalance();
		acc.calculateInterest();
		
	}

}
