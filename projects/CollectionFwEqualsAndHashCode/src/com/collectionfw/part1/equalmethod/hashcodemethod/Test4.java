/*Q8 — Multiple fields ⭐⭐

Create BankAccount:

class BankAccount {
    String holderName;
    int accountNumber;
    String branch;

    BankAccount(String holderName, int accountNumber, String branch) {
        this.holderName = holderName;
        this.accountNumber = accountNumber;
        this.branch = branch;
    }
}

Two accounts should be considered equal only when all three fields match.

Write equals().*/
package com.collectionfw.part1.equalmethod.hashcodemethod;


class BankAccount {
    String holderName;
    int accountNumber;
    String branch;

    BankAccount(String holderName, int accountNumber, String branch) {
        this.holderName = holderName;
        this.accountNumber = accountNumber;
        this.branch = branch;
    }
    @Override
    public boolean equals(Object  obj)
    {
    	if(this==obj)
    		return true;
    	if(obj==null)
    		return false;
    	if(getClass()!=obj.getClass())
    		return false; 
    	BankAccount acc=(BankAccount) obj;
    	return this.accountNumber==acc.accountNumber && this.holderName.equals(acc.holderName)
    			&& this.branch.equals(acc.branch);
    }
}
public class Test4 {

	public static void main(String[] args) {
		BankAccount acc1=new BankAccount("Rudresh HJ", 998457, "Punjab National Bank");
		BankAccount acc2=new BankAccount("Rudresh HJ", 998457, "Punjab National Bank");
		
		System.out.println(acc1.equals(acc2));

	}

}
