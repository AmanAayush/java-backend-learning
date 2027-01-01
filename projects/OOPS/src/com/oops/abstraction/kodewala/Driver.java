/*Create an abstract class BankAccount with an abstract method calculateInterest().
 * Implement SavingAccount and FixedDepositAccount classes that provide different interest
 * calculation Logic.*/
package com.oops.abstraction.kodewala;

abstract class BankAccount
{
	public abstract void calculateInterest(double amount); 
}

class SavingAccount1 extends BankAccount
{

	@Override
	public void calculateInterest(double amount) 
	{
		double interest = (amount*3.5)/100;//if ROI is = 3.5%
		amount=amount+interest;
		System.out.println("Saving Account Interest: ₹" + interest);
		System.out.println("Total Amount:₹ "+amount);
		
	}
	
}

class FixedDepositAccount extends BankAccount
{

	@Override
	public void calculateInterest(double amount) 
	{
		double interest = (amount*7.0)/100;//if ROI is = 7.0%
		amount=amount+interest;
		System.out.println("Fixed Deposit Account Interest: ₹"+interest);
		System.out.println("Total Amount:₹ "+amount);
		
		
	}
	
}
public class Driver 
{

	public static void main(String[] args) {
		BankAccount acc1 =new  SavingAccount1();
				BankAccount acc2=new FixedDepositAccount();
				acc1.calculateInterest(1200000);
				System.out.println();
				acc2.calculateInterest(2500000);

	}

}
