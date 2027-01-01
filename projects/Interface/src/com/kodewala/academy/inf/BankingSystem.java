package com.kodewala.academy.inf;
interface IBankAccount
{
	double MIN_BALANCE=500;
	void deposit(double amount);
	void withdraw(double amount);
	void checkBalance();
}
class  SavingAccount implements IBankAccount
{
	private double accBalance;
	SavingAccount( double accBalance)
	{
		this.accBalance=accBalance;
	}
	@Override
	public void deposit(double amount)
	{ 
		
		if(amount > 0)
		{
			System.out.println("₹" +amount+ "credited into your Saving Account.");
			accBalance=accBalance+amount;
		}
		else
		{
			System.out.println("Invalid Amount");
		}
	}
	@Override
	public void withdraw(double amount)
	{
		if ((accBalance - amount) >= MIN_BALANCE && amount > 0)
		{
			System.out.println("₹" +amount+ "debited from your Saving Account.");
			accBalance=accBalance-amount;
		}
		else
		{
			System.out.println("Insufficient Balance.");
		}
	}
	@Override
	public void checkBalance()
	{
		System.out.println("Balance is: ₹"+accBalance);
	}
}
class  CurrentAccount implements IBankAccount
{
	private double accBalance;
	CurrentAccount( double accBalance)
{
	this.accBalance=accBalance;
}
	@Override
	public void deposit(double amount)
	{
		if(amount > 0)
		{
			System.out.println("₹" +amount+ " credited into your Saving Account.");
			accBalance=accBalance+amount;
		}
		else
		{
			System.out.println("Invalid Amount");
		}
	}
	@Override
	public void withdraw(double amount)
	{
		if ((accBalance - amount) >= MIN_BALANCE && amount > 0)
		{
			System.out.println("₹" +amount+ " debited from your Saving Account.");
			accBalance=accBalance-amount;
		}
		else
		{
			System.out.println("Insufficient Balance.");
		}
	}
	@Override
	public void checkBalance()
	{
		
		System.out.println("Balance is: ₹"+accBalance);
	}
}
public class BankingSystem {

	public static void main(String[] args) {
		IBankAccount payment=new SavingAccount(1200000);
		payment.deposit(1750000);
		payment.withdraw(12000);
		payment.checkBalance();
		System.out.println();
		IBankAccount payment1=new CurrentAccount(2200000);
		payment.deposit(1250000);
		payment.withdraw(7500);
		payment.checkBalance();
	}

}
