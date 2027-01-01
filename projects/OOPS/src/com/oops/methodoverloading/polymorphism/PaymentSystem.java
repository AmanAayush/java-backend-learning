/*Implement a payment system where users can pay using a credit card,UPI,or wallet by overloading the
 * processPayment() method.*/
package com.oops.methodoverloading.polymorphism;

class Payment
{
	void processPayment(double amount,int OTP)
	{
		System.out.println("₹"+amount+" paid using Credit Card.");
	}
	void processPayment(double amount,String upiPass)
	
	{
		System.out.println("₹"+amount+" paid using UPI.");
	}
	
	void processPayment(double amount, String walletPass, int appMPIN) 
	{

        int storedMPIN = 1234;
        String storedPass = "9875";

        if (appMPIN == storedMPIN) 
        {
            if (amount > 0 && walletPass.equals(storedPass)) 
            {
                System.out.println("₹" + amount + " paid using Wallet.");
            } 
            else 
            {
                System.out.println("Invalid Amount or Wrong Password for Wallet.");
            }
        } 
        else 
        {
            System.out.println("WRONG PIN!! TRY AGAIN.");
        }
    }
}
	
public class PaymentSystem {

	public static void main(String[] args) {
		
		Payment payment1=new Payment();
		payment1.processPayment(15000, 1425);
		System.out.println();
		Payment payment2=new Payment();
		payment2.processPayment(10000, "7447");
		System.out.println();
		Payment payment3=new Payment();
		payment3.processPayment(450, "9875", 0000);
	}

}
