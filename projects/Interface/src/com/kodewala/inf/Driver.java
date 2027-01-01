package com.kodewala.inf;

interface IPayment //(an Interface before Java 8)
{
	public static final int LIMIT=100;
	public abstract void pay();//What to do
	public abstract void cancelPay();//What to do
	
	void checkLimit();
}
class SBI implements IPayment
{
	@Override
	public void pay()//How to do
	{
		
	}
	@Override
	public void cancelPay()//How to do
	{
		
	}
	@Override
	public void checkLimit()
	{
		
	}
}

class UBGB implements IPayment{
	@Override
	public void pay()//How to do
	{
		
	}
	@Override
	public void cancelPay()//How to do
	{
		
	}
	@Override
	public void checkLimit()
	{
		
	}
}
public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
