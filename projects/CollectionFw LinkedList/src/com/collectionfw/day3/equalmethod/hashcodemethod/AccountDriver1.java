/*Q3 — Add null handling

Given:

class Account {
    int accountNumber;

    Account(int accountNumber) {
        this.accountNumber = accountNumber;
    }
}

Write a proper equals() method where:

Account a1 = new Account(101);

System.out.println(a1.equals(null));

should return:

false

Your method should not throw an exception.*/
package com.collectionfw.day3.equalmethod.hashcodemethod;
class AccountICICI {
    int accountNumber;

    AccountICICI(int accountNumber) {
        this.accountNumber = accountNumber;
    }

	

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		AccountICICI other = (AccountICICI) obj;
		if (accountNumber != other.accountNumber)
			return false;
		return true;
	}
    
}
public class AccountDriver1 {

	public static void main(String[] args) {
		AccountICICI a1 = new AccountICICI(101);

		System.out.println(a1.equals(null));


	}

}
