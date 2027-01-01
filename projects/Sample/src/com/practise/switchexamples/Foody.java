/*10. Small Practice for You

Try coding this.

Program: Food Ordering System

User enters:

pizza
burger
pasta
sandwich

Use switch with String.

Output example:

pizza → Your pizza order is placed
  */

package com.practise.switchexamples;
import java.util.*;
public class Foody {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		while(true)
		{
		System.out.println("Choose your food from the Menu given below :-"
				+ "\n1.Pizza"
				+ "\n2.Burger"
				+ "\n3.Pasta"
				+ "\n4.Sandwich");
		
		System.out.println("Please Enter the Name of the food you want to order:- ");
		
		String order=sc.nextLine().toLowerCase();
		switch (order) 
		{
		case "pizza":
		{
			System.out.println("Your Pizza order is Placed.");
		}
			break;
		case "burger":
		{
			System.out.println("Your Burger order is Placed.");
		}
			break;
		case "pasta":
		{
			System.out.println("Your Pasta order is Placed.");
		}
			break;
		case "sandwich":
		{
			System.out.println("Your Sandwich order is Placed.");
		}
			break;

		default:
			System.out.println("Item is Not available.");
			System.out.println("Restaurant will reopen Tomorrow at 11 A.M");
			break;
		}
		 
		System.out.println("\nDo you want to reOrder?");
		System.out.println("1.Yes");
		System.out.println("2.NO");
		int reOrder=sc.nextInt();
		sc.nextLine().toLowerCase();
		if(reOrder==2)
		{
			System.out.println("Thank You For Ordering from Foody.");
			break;
		}
		
		
		
		}
		
		
		// TODO Auto-generated method stub

	}

}
