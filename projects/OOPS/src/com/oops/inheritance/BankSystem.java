package com.oops.inheritance;

class Acc
{
	private double balance;//Encapsulation using Private
	Acc(double balance)
	{
		this.balance=balance;
	}
	
	public double showBalance()//getter method
	{
		return balance;
	}
}

class SavingAccount extends Acc
{
	double interestRate;
	SavingAccount(double balance,double interestRate)
	{
		super(balance);
		this.interestRate=interestRate;
	}
	
	public void calculateInterest()
	{
		double interest=showBalance()*interestRate/100;
		System.out.println("Interest :₹ "+interest);
		
	}
}

public class BankSystem {

	public static void main(String[] args) {
		SavingAccount sa1=new SavingAccount(1000000,4);
		sa1.calculateInterest();
		System.out.println("Balance :₹ "+sa1.showBalance());
		

	}

}
