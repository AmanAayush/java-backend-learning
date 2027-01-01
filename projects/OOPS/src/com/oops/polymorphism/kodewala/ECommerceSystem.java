/**Requirements*: 

Polymorphism – E-Commerce Payment System

	1.	Create a generic payment type to represent common payment behavior.
	2.	Implement multiple payment methods like Credit Card, UPI, and Wallet.
	3.	Each payment method should process payment in its own way (different message).
	4.	Use a common parent reference to store all payment objects.
	5.	Demonstrate runtime polymorphism by calling the same payment action on all objects.
	6.	Allow adding new payment methods without changing existing logic.*/
package com.oops.polymorphism.kodewala;

class PaymentMethod
{
	public void pay(double amount)
	{
		System.out.println("Processing payment...");
	}
}
class CreditCard extends PaymentMethod
{
	@Override
	public void pay(double amount)
	{
		System.out.println("₹"+amount+" paid using Credit Card.");
	}
}
class UPI extends PaymentMethod
{
	@Override
	public void pay(double amount)
	{
		System.out.println("₹"+amount+" paid using UPI.");
	}
}
class Wallet extends PaymentMethod
{
	@Override
	public void pay(double amount)
	{
		System.out.println("₹"+amount+" paid using Wallet.");
	}
}
public class ECommerceSystem {

	public static void main(String[] args) {
		
		PaymentMethod pay1=new CreditCard();
		PaymentMethod pay2=new UPI();
		PaymentMethod pay3=new Wallet();
		
		pay1.pay(10000);
		System.out.println();
		pay2.pay(2500);
		System.out.println();
		pay3.pay(645);
		
	}

}
