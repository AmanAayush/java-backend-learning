/*while Loop Practice (3 Questions)
1. ATM Withdrawal System

User enters withdrawal amount repeatedly.

Rules

Balance = 10000

Keep withdrawing until balance becomes 0 or user stops.

Example

Enter withdrawal amount:
2000

Remaining balance: 8000

Stop if balance is 0.*/
package com.loops.practise;
import java.util.*;
public class ATMWithdrawlSystem {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		
int accBalance=10000;
System.out.println("Enter the WithDrawl Amount: ");
int amount=sc.nextInt();
while(amount !=0 && amount<=accBalance)
{
		 System.out.println("Transaction processed.....");
		  accBalance=accBalance-amount;
		 System.out.println("Remaining Balance is : "+accBalance);
		 if(accBalance==0)
		 {
			 System.out.println("Insufficient Balance.");
			 break;
		 }
		 System.out.println("Enter Withdrawl Amount(0 to Stop):  ");
		 amount=sc.nextInt();
	
	
}
System.out.println("Thank You for Using SBI ATM.");

	}

}
