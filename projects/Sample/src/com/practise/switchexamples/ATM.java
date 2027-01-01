/* 
 * Display ATM Menu:-

When the program starts, print this menu:

------ ATM MACHINE ------
1. Check Balance
2. Withdraw Money
3. Deposit Money
4. Exit
Take User Input:-
Use Scanner to take input from the user.
 */

package com.practise.switchexamples;
import java.util.*;
public class ATM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("------ ATM MACHINE ------");
		System.out.println("1.Check Balance");
		System.out.println("2.Withdraw Money");
		System.out.println("3.Deposit Money");
		System.out.println("4.Exit");
		System.out.println("Please Enter your Choice(1 to 4): ");
		Scanner sc=new Scanner(System.in);
		int choice=sc.nextInt();
		switch (choice) {
		case 1:
		{
			System.out.println("Your current balance is: ₹10000");
		}
			
			break;
		case 2:
		{
			int pin=1000;
					int enterPin;
			System.out.println("Please Enter Your ATM Pin and Then Press Enter.");
			enterPin=sc.nextInt();
			while(enterPin != pin)
				
			{
				System.out.println("Incorrect PIN Code.");
				enterPin=sc.nextInt();
			}
			System.out.println("Transaction Processed.");
			}
			
			break;
		case 3:
		{
			System.out.println("Amount is credited to your Bank Acc.No:XXXXXXXX9525");
		}
			
			break;
		case 4:
		{
			System.out.println("Thank You for Using The SBI ATM.");
		}
			
			break;

		default:
		{
			System.out.println("Invalid choice..");
		}
			break;
		}
		

	}

}
