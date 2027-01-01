package com.oops.inheritance.methodoverriding.kodewala;

class Account{
	void doTransfer(double amount)
	{
		System.out.println("Doing Fund Transfer at a default interest rate of 3% .");
		int rate=3;
		double interest=amount*rate/100;
		System.out.println("Interest is : ₹"+interest);
	}
}
class SavingAccount extends Account
{
	@Override
	void doTransfer(double amount)
	{
		System.out.println("SavingAccount.doTransfer()!!Doing Fund Transfer at a interest rate of 5% .");
		int rate=5;
		double interest=amount*rate/100;
		System.out.println("Interest is : ₹"+interest);
	}
}
class CurrentAccount extends Account
{
	@Override
	void doTransfer(double amount)
	{
		System.out.println("CurrentAccount.doTransfer()!!Doing Fund Transfer at a  interest rate of 0% .");
		int rate=0;
		double interest=amount*rate/100;
		System.out.println("Interest is : ₹"+interest);
	}
}
public class Driver {

	public static void main(String[] args) {
		Account acc1=new SavingAccount();
		
		Account acc2=new CurrentAccount();
		
		acc1.doTransfer(2500000);
		System.out.println();
		acc2.doTransfer(800000);

	}

}
