/*WAP to provide discount to customers based on customer type:-
 Gold -> 10%
 Silver-> 5%
 Platinum -> 15%
 Others -> No discount but notify that other type found.
 */
package com.practise.switchexamples;

import java.util.Scanner;

public class Customer {
	
	public static void discountRate()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("----OUR CUSTOMER TYPE----");
		System.out.println("1.Gold");
		System.out.println("2.Silver");
		System.out.println("3.Platinum");
		System.out.println("4.Others");
		System.out.println("Please choose the customer type from (1 to 4) : ");
		int type = sc.nextInt();
		switch (type) {
		case 1:
			System.out.println("Discount = 10%");
			
			break;
case 2:
	System.out.println("Discount = 5%");
			break;
case 3:
	System.out.println("Discount = 15%");
	break;
case 4:
	System.out.println("No Discount."+"Other Type Customer Found.");
	break;

		default:
			System.out.println("Invalid Input.");
			break;
		}

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Customer.discountRate();
	}

}
