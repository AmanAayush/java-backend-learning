/*1. Payment Gateway System
Scenario

An e-commerce website supports multiple payment methods.

Requirements

Create an abstract class Payment.

Abstract Method:

processPayment(double amount)

Concrete Method:

displayPaymentStatus()

Create subclasses:

CreditCardPayment
UPIPayment
NetBankingPayment

Each subclass should provide its own implementation of processPayment().

Industry Relevance

Similar to how payment systems work in companies like Paytm, PhonePe, and Razorpay.*/
package com.oops.abstraction.kodewala;

abstract class Payment{
	public abstract void  processPayment(double amount);
	public void displayPaymentStatus()
	{
		 System.out.println("Payment Process Completed.");
	}
}
class CreditCardPayment extends Payment
{
	String pin="1234";
	String enteredPIN;
	CreditCardPayment(String enteredPIN)
	{
		this.enteredPIN=enteredPIN;
	}
	

	@Override
	public void processPayment(double amount) 
	{
		if(amount>0 && enteredPIN.equalsIgnoreCase(pin))
		{
			System.out.println("₹" +amount+ " Paid using Credit Card.");
		}
		else
		{
			System.out.println("Wrong PIN or INVALID Amount!!!!");
		}
	}
	
}
class UPIPayment extends Payment
{
	String upiPIN="2001";
	String enteredPIN;
	UPIPayment(String enteredPIN)
	{
		this.enteredPIN=enteredPIN;
	}

	@Override
	public void processPayment(double amount) 
	{
		if(amount>0 && enteredPIN.equalsIgnoreCase(upiPIN))
		{
			System.out.println("₹" +amount+ " Paid using PhonePe.");
		}
		else
		{
			System.out.println("Wrong PIN or INVALID Amount!!!!");
		}
		
	}
	
}
class NetBankingPayment extends Payment
{
	String password="6774";
	String enteredPassword;
	NetBankingPayment(String enteredPassword)
	{
		this.enteredPassword=enteredPassword;
	}

	@Override
	public void processPayment(double amount) {
		
		if(amount>0 && enteredPassword.equalsIgnoreCase(password))
		{
			System.out.println("₹" +amount+ " Paid using SBIUNO.");
		}
		else
		{
			System.out.println("Wrong PIN or INVALID Amount!!!!");
		}
	}
	
}
public class PaymentGatewaySystem {

	public static void main(String[] args) {
		
		Payment payment1=new CreditCardPayment("1234");
		Payment payment2=new UPIPayment("2000");
	    Payment payment3=new NetBankingPayment("6774");
	    payment1.processPayment(7600);
	    System.out.println();
	    payment2.processPayment(7800);
	    System.out.println();
	    payment3.processPayment(12500);
		
		
	}

}
