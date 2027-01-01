package com.collectionfw.day3.equalmethod.hashcodemethod;
class Account
{
	String accHolderName;
	int accountNumber;
	public Account(String accHolderName, int accountNumber) 
	{
		this.accHolderName = accHolderName;
		this.accountNumber = accountNumber;
	}
	
	@Override
	public boolean equals(Object obj) {
		//Downcasting
		Account acc2=(Account) obj;
		return this.accHolderName.equals(acc2.accHolderName) && this.accountNumber==acc2.accountNumber;
	}
	
	
}
public class AccountDriver {

	public static void main(String[] args) {
		Account acc1=new Account("Rudresh HJ",102283049);
		Account acc2=new Account("Rudresh HJ",102283049);
		System.out.println(acc1==acc2);// returns object memeory refernce
		System.out.println(acc1.equals(acc2));//by default it also returns object memory refernce.
		
	}

}
