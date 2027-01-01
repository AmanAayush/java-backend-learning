package com.string.kodewala;
class Account
{
	String accountHolderName;

public Account(String _accountHolderName)
{
	this.accountHolderName=_accountHolderName;
}
}
public class Driver 
{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Account acc1=new Account("Kodewala");
Account acc2=new Account("Kodewala");
System.out.println(acc1.equals(acc2));
}

}
