/*Example 1 – Day of Week*/
package com.practise.controlflow;
import java.util.*;
public class SwitchExample {

	public static void main(String[] args) {
	
		Scanner sc=new Scanner(System.in);
		System.out.println("Please choose a Day (1 to 7): ");
		int day=sc.nextInt();
		switch (day) {
		case 1:
		{
			System.out.println("Day is Monday.");
		}
			
			break;
		case 2:
		{
			System.out.println("Day is Tuesday.");
		}
			
			break;
		case 3:
		{
			System.out.println("Day is Wednesday.");
		}
			
			break;
		case 4:
		{
			System.out.println("Day is Thursday.");
		}
			
			break;
		case 5:
		{
			System.out.println("Day is Friday.");
		}
			
			break;
		case 6:
		{
			System.out.println("Day is Saturday.");
		}
			
			break;
		case 7:
		{
			System.out.println("Day is Sunday");
		}
			
			break;

		default:
			System.out.println("Invalid Input.");
			break;
		}

	}

}
