/*The ATM lets you deposit and withdraw money,but it keeps important information like your balance and 
 * PIN private and secure.You can only access this information through specific actions (methods)
 * provided by the ATM,ensuring that everything stays safe.*/
package com.oops.encapsulation;

public class ATM 
{
private double balance;
private String pin;

public ATM(double _balance,String _pin)
{
	this.balance=_balance;
	this.pin=_pin;
}

public double getBalance()
{
	return balance;
}

public void deposit(double amount,String enteredPin)
{
	if(amount > 0 && enteredPin.equals(pin))
	{
		balance=balance+amount;
		System.out.println("Deposited Amount is :₹"+amount);
		
	}
	else
	{
		System.err.println("Invalid Amount!"+"Wrong PIN!");
	}
	
}
public void withdraw(double amount,String enteredPin)
{
	if(enteredPin.equals(pin) && amount<=balance)
    {
		balance = balance-amount;
		System.out.println("Withdraw Amount is :₹"+amount);
	}
	else
	{
		System.err.println("Invalid Amount!"+"Wrong PIN!");
	}
}
	
}
