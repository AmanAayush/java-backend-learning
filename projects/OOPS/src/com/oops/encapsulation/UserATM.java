package com.oops.encapsulation;

public class UserATM {

	public static void main(String[] args)
	{
		ATM user1=new ATM(845312.65,"6016");
		user1.deposit(115000.00,"6016");
		user1.withdraw(10000.00, "6016");
		System.out.println("\nRemaining Balance is :₹"+user1.getBalance());
		
	}

}
