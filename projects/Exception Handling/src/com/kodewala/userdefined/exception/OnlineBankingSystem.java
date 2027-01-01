/*Online Banking System

Create:

1)Account
  Data Members:-
   i)accountHolderName
   ii)balance
   
2)Methods
  i)deposit(double amount)
  ii)withdraw(double amount)
  
3)Custom Exceptions
  i)InsufficientBalanceException

     Thrown when:
     withdrawAmount > balance

   ii)InvalidAmountException

       Thrown when:
        amount <= 0
        
        
Sample Execution:-
Balance : 10000

Withdraw : 15000

Exception :
Insufficient Balance*/
package com.kodewala.userdefined.exception;
class InvalidAmountException extends Exception
{
	InvalidAmountException(String message)
	{
		super(message);
	}
}
class BankingInsufficientBalanceException  extends Exception
{
	BankingInsufficientBalanceException(String message)
	{
		super(message);
	}
}
class Account
{
	String accountHolderName;
	private double balance;
	Account(String accountHolderName,double balance)
	{
		this.accountHolderName=accountHolderName;
		this.balance=balance;
	}
	public void deposit(double amount) throws InvalidAmountException
	{
		if(amount<=0)
		{
			throw new InvalidAmountException("Invalid Amount.");
		}
		else
		{
			balance=balance+amount;
			System.out.println("₹"+amount+" Amount Deposited Successfully.");
		}
	}
	public void withdraw(double withdrawAmount) throws BankingInsufficientBalanceException
	{
		if(withdrawAmount>balance)
		{
			throw new BankingInsufficientBalanceException("In Sufficient Balance.");
		}
		else
		{
			balance=balance-withdrawAmount;
			System.out.println("₹"+withdrawAmount+" withdrawn successfully.");
			System.out.println("Remaining Balance:₹"+getBalance());
		}
	}
	public double getBalance()
	{
		return balance;
	}
}
public class OnlineBankingSystem {

	public static void main(String[] args) {
		Account acc1=new Account("Shantanu",25000);
		try
		{
			acc1.deposit(0);
		}
		catch(InvalidAmountException e)
		{
			System.err.println(e.getMessage());
		}
		
		try 
		{
			acc1.withdraw(45000);
		}
		catch(BankingInsufficientBalanceException e)
		{
			System.err.println(e.getMessage());
		}
		
	}

}
