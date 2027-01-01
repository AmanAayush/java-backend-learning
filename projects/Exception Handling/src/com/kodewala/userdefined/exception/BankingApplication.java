/*2. Banking Application
Scenario

Customer wants to withdraw money.

Custom Exception
InsufficientBalanceException
Condition

If withdrawal amount > available balance.

Example
Balance = 5000
Withdraw = 7000
Output
Insufficient Balance.*/


package com.kodewala.userdefined.exception;

class InsufficientBalanceException extends Exception
{
	InsufficientBalanceException(String message)
	{
		super(message);
	}
}
public class BankingApplication {
 private double balance;
 
BankingApplication(double balance)
{
	this.balance=balance;
	
}
public void withdraw(double amount) throws InsufficientBalanceException
{
	if(amount > balance)
	{
		throw new InsufficientBalanceException("Insufficient Balance.");
	}
	else
	{
		System.out.println("Transaction Successful.");
		balance=balance-amount;
		System.out.println("Remaining Balance:₹"+balance);
	}
}
	public static void main(String[] args) {
		BankingApplication pay=new BankingApplication(22000);
		try
		{
			pay.withdraw(55500);
		}
		catch (InsufficientBalanceException e) {
			System.err.println(e.getMessage());
		}
		
	}

}
