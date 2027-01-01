package com.kodewala.multipleinheritance.inf;
//methods in Interface are by Default public and abstract.
interface IPayment
{
	public abstract void pay(double amount);
}

interface ICancelPayment
{
	public abstract void cancelPayment(String txnID);
}

class UBGB implements  IPayment,ICancelPayment
{
	@Override
	public void pay(double amount)
	{
		System.out.println("₹"+ amount +" Paid using UBGB UPI." );
	}
	@Override
	public void cancelPayment(String txnID)
	{
		System.out.println("UBGB Payment cancelled successfully with "+ txnID);
	}
}
public class BankingSystem {

	public static void main(String[] args) {
		
		IPayment payment=new UBGB();
		payment.pay(10000);
		System.out.println();
		ICancelPayment payment1=new UBGB();
		payment1.cancelPayment("UPIUBGB2300TXN");
	}

}
