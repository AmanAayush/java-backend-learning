/*10. Payment Gateway (Interview Favorite)
Scenario

User makes payment.

Custom Exception
PaymentFailedException
Condition

Transaction declined by bank.

Output
Payment Failed.*/
package com.kodewala.userdefined.exception;
class PaymentFailedException extends Exception
{
	PaymentFailedException(String message)
	{
		super(message);
	}
}
public class PaymentGateway 
{
	boolean isPaymentStatus;
	
	PaymentGateway(boolean isPaymentStatus)
	{
		this.isPaymentStatus=isPaymentStatus;
	}
	public void payment() throws PaymentFailedException
	{
		if(!isPaymentStatus)
		{
			throw new PaymentFailedException("Payment Failed.");
		}
	}
	public static void main(String[] args) 
	{
		PaymentGateway  payment = new PaymentGateway (false);
		try
		{
			payment.payment();
		}
		catch(PaymentFailedException e)
		{
			System.err.println(e.getMessage());
		}
	}

}
