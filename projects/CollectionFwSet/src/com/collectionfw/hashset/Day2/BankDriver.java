package com.collectionfw.hashset.Day2;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

class HDFCBank
{
	int accountNumber;
	String accHolderName;
	double balance;
	public HDFCBank(int accountNumber,String accHolderName,double balance) {
		this.accountNumber=accountNumber;
		this.accHolderName=accHolderName;
		this.balance=balance;
		
	}
	@Override
	public int hashCode() 
	{
		return Objects.hash(this.accountNumber,this.accHolderName,this.balance);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		HDFCBank account = (HDFCBank) obj;
		return this.accHolderName.equals(account.accHolderName) && this.accountNumber==account.accountNumber && Double.compare(this.balance,account.balance)==0;
	}
	@Override
	public String toString()
	{
		return "Account Number:"+accountNumber+",Account Holder Name:Mr."+accHolderName+" ,Balance:₹"+balance;
	}
}
public class BankDriver {

	public static void main(String[] args) {
	HashSet<HDFCBank> set= new HashSet<>();
	set.add(new HDFCBank(10001, "Aman Aayush", 1450000.0));
	set.add(new HDFCBank(10002, "Baliram Ram", 5000.0));
	set.add(new HDFCBank(10003, "Narinder Yadav", 2500.0));
	set.add(new HDFCBank(10004, "Lakhan Yadav", 3000.0));
	set.add(new HDFCBank(10005, "Shriya Sharma", 450000.0));
	
	Iterator<HDFCBank> itr = set.iterator();
	while(itr.hasNext())
	{
		System.out.println(itr.next());
	}

	}

}
