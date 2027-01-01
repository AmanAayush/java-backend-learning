package com.revision.oops.encapsulation;

public class SBIUser {

	public static void main(String[] args) {
		SBIAccount user1=new SBIAccount(1450000);
		user1.checkBalance(4444);
		
		SBIAccount user2=new SBIAccount(5450000);
		user2.deposit(1250000);
		user2.withdraw(1004900, 5555);
		user1.checkBalance(5555);
	}

}
