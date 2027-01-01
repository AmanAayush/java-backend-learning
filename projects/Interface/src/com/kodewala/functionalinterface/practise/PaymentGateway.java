/*Level 6: Interview Level
18. Payment Gateway

Interface:

void pay(double amount);

Implement using Lambda.

Example:

Payment of ₹5000 successful.*/
package com.kodewala.functionalinterface.practise;
@FunctionalInterface
interface IPaymentGayteway
{
	void pay(double amount);
	
}
public class PaymentGateway {
    String pin="1234";
    String enteredPin;
	double accBalance;
	PaymentGateway(double accBalance, String enteredPin)
	{
		this.accBalance=accBalance;
		this.enteredPin=enteredPin;
	}
	public static void main(String[] args) {
		PaymentGateway  payment= new PaymentGateway(2500000,"1234");
		IPaymentGayteway pay = amount ->
		{
			if(amount <= payment.accBalance && payment.pin.equals(payment.enteredPin))
			{
				System.out.println("Payment of ₹"+ amount +" successful.");
				
			}
			else
			{
				System.out.println("Invalid Amount.");
			}
		};
		
		pay.pay(12000);
	}

}
