package com.oops.abstraction.kodewala;
abstract class Account
{
	double balance;
	Account(double balance)
	{
		this.balance=balance;
	}
	abstract void calculateInterest();//Abstract method without Body
	public void showBalance()//Regular Method with body
	{
		System.out.println("Balance:₹"+balance);
	}
}
class SavingAccount extends Account
{
	double interestRate;
	SavingAccount(double balance,double interestRate)
	{
		super(balance);
		this.interestRate=interestRate;
		
	}
	public void calculateInterest()
	{
		double interest=(balance*interestRate)/100;
		balance=balance+interest;
		System.out.println("Interest added:₹"+interest);
	}

}
class CurrentAccount extends Account
{
	CurrentAccount(double balance)
	{
		super(balance);
	}
	public void calculateInterest()
	{
		System.out.println("No interest for Current Account.");
	}
}
	
public class BankingSystem 
{

	public static void main(String[] args) 
	{
		Account saving=new SavingAccount(2500000,3);
		saving.calculateInterest();
		saving.showBalance();
		System.out.println();
		Account current=new CurrentAccount(500000);
		current.showBalance();
		current.calculateInterest();
	}

}
