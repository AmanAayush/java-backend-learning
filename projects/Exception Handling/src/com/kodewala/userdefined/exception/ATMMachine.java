/*3. ATM Machine
Scenario:-

User enters ATM PIN.

Custom Exception
InvalidPinException
Condition

If entered PIN does not match actual PIN.

Output
Invalid PIN Entered.*/
package com.kodewala.userdefined.exception;
import java.util.*;
class InvalidPinException extends Exception
{
	InvalidPinException(String message)
	{
		super(message);
	}
}
public class ATMMachine {
 private final String PIN="1234";
	public static void main(String[] args) {
		ATMMachine atm=new ATMMachine();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter PIN:");
		String enteredPIN=sc.nextLine();
		
		 try
		 {
			 if(!atm.PIN.equals(enteredPIN))
			 {
				throw new  InvalidPinException("Invalid PIN Entered.");
			 }
			 else
			 {
				 System.out.println("Your transaction is being processed. Please wait.");
			 }
		 }
		 catch ( InvalidPinException e) 
		 {
			System.err.println(e.getMessage());
		 }
		 sc.close();

	}

}
