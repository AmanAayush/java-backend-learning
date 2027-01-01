/*Implement payment system for national bank.

Supported features:

payment
stopCheque
cancelTxn
changeLimit-> limit should not be more than 100K/one lakh

These features should be implemented by:

PNB Bank
HDFC Bank
SBI Bank*/
package com.kodewala.inf;
interface INationalBank{
	 int MAX_LIMIT=100000;
	public abstract void payment(double amount);
	public abstract void stopCheque(int chequeNo);
	public abstract void cancelTxn(String txnID);
	public abstract void changeLimit(int newLimit);
	void printPassBook();
	
}
class PNBBank implements INationalBank
{
	 
	//private int currentLimit=50000;
	@Override
	public void payment(double amount)
	{
		if(amount<=MAX_LIMIT)
		{
			System.out.println("PNB: Paymemt of ₹" +amount+ "successful.");
		}
		else
		{
			System.out.println("PNB: Payment failed. Limit exceeded.");
		}
	}
	@Override
	public void stopCheque(int chequeNo)
	{
		System.out.println("PNB: Cheque No " + chequeNo + " stopped.");
	}
	@Override
	public void cancelTxn(String txnID)
	{
		System.out.println("PNB: Transaction " + txnID + " cancelled.");
	}
	@Override
	public void changeLimit(int newLimit)
	{
		if(newLimit <= MAX_LIMIT)
		{
			int currentLimit = newLimit;
			System.out.println("PNB: Limit changed to ₹" + currentLimit);
		}
		else
		{
			System.out.println("PNB: Limit cannot exceed ₹100000");
		}
	}
	@Override
	public void printPassBook() {
		// TODO Auto-generated method stub
		
	}
}
class HDFCBank implements INationalBank
{
	@Override
	public void payment(double amount)
	{
		if(amount<=MAX_LIMIT)
		{
			System.out.println("HDFC: Paymemt of ₹" +amount+ "successful.");
		}
		else
		{
			System.out.println("HDFC: Payment failed. Limit exceeded.");
		}
	}
	@Override
	public void stopCheque(int chequeNo)
	{
		System.out.println("HDFC: Cheque No " + chequeNo + " stopped.");
	}
	@Override
	public void cancelTxn(String txnID)
	{
		System.out.println("HDFC: Transaction " + txnID + " cancelled.");
	}
	@Override
	public void changeLimit(int newLimit)
	{
		if(newLimit <= MAX_LIMIT)
		{
			int currentLimit = newLimit;
			System.out.println("HDFC: Limit changed to ₹" + currentLimit);
		}
		else
		{
			System.out.println("HDFC: Limit cannot exceed ₹100000");
		}
	}
	@Override
	public void printPassBook() {
		// TODO Auto-generated method stub
		
	}
	
}
class SBIBank implements INationalBank
{
	@Override
	public void payment(double amount)
	{
		if(amount<=MAX_LIMIT)
		{
			System.out.println("SBI: Paymemt of ₹" +amount+ "successful.");
		}
		else
		{
			System.out.println("SBI: Payment failed. Limit exceeded.");
		}
	}
	@Override
	public void stopCheque(int chequeNo)
	{
		System.out.println("SBI: Cheque No " + chequeNo + " stopped.");
	}
	@Override
	public void cancelTxn(String txnID)
	{
		System.out.println("SBI: Transaction " + txnID + " cancelled.");
	}
	@Override
	public void changeLimit(int newLimit)
	{
		if(newLimit <= MAX_LIMIT)
		{
			int currentLimit = newLimit;
			System.out.println("SBI: Limit changed to ₹" + currentLimit);
		}
		else
		{
			System.out.println("SBI: Limit cannot exceed ₹100000");
		}
	}
	@Override
	public void printPassBook() {
		// TODO Auto-generated method stub
		
	}
	
}
public class PaymentSystem {

	public static void main(String[] args) {
	
		INationalBank payment=new PNBBank();
		payment.payment(12000);
		payment.stopCheque(23658974);
		payment.cancelTxn("TXN01453PhonePe");
		payment.changeLimit(85000);
	}

}
