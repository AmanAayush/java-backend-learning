package com.collectionfw.day3.equalmethod.hashcodemethod;
class AccountDetails
{
	String accHolderName;
	int accountNumber;
	public AccountDetails(String accHolderName, int accountNumber) 
	{
		this.accHolderName = accHolderName;
		this.accountNumber = accountNumber;
	}
	
	@Override
	public int hashCode() 
	{
		return (this.accHolderName + this.accountNumber).hashCode();
	}

	@Override
	public boolean equals(Object obj) 
	{
		AccountDetails acc2=(AccountDetails) obj;
		return this.accountNumber==acc2.accountNumber && this.accHolderName.equals(acc2.accHolderName);
	}
	
	
}
public class HashCodeDriver {

	public static void main(String[] args) {
		AccountDetails acc1=new AccountDetails("Rudresh HJ",102283049);
		AccountDetails acc2=new AccountDetails("Rudresh HJ",102283049);
		System.out.println(acc1==acc2);// returns object memeory refernce
		System.out.println(acc1.equals(acc2));//by default it also returns object memory refernce.

		
		System.out.println("Acc1's Hash Code: "+acc1.hashCode());
		System.out.println("Acc2's Hash Code: "+acc2.hashCode());
	}

}
