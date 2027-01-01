/*2. Online Payment Gateway

Create interfaces:

IPayment
IRefund
Requirements
IPayment

Method:

pay(double amount)
IRefund

Method:

refund(String txnId)
PhonePe class

Implement both interfaces.

Task

Demonstrate:

multiple inheritance
method overriding
runtime polymorphism*/
package com.kodewala.multipleinheritance.inf;
interface Payment
{
	void pay(double amount);
}

interface IRefund
{
	void refund(String txnID);
}
class PhonePe implements Payment,IRefund
{
	private double balance;
	PhonePe(double balance)
	{
		this.balance=balance;
	}

	@Override
	public void refund(String txnID) 
	{
		
		System.out.println("Your debited amount with " +txnID+ " will be refunded within 48 working hours.");
	}

	@Override
	public void pay(double amount)
	{
		if(amount<=balance && amount>0)
			
		{
			System.out.println("₹"+amount+" debited from your PhonePe UPI");
			balance=balance-amount;
		}
		else
		{
			System.out.println("Insufficient Balance.");
		}
	}
	
}
public class OnlinePaymentGateway {

	public static void main(String[] args) {
		Payment payment=new PhonePe(1000000);
		payment.pay(10000);
		IRefund payment2=new PhonePe(550000);
		payment2.refund("PhonePetxn23409823-05-2026/SBI/Harinagar");
	}

}
