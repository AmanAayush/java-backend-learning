/* Scenario

An ATM machine allows 3 attempts to enter the correct PIN.
If the correct PIN is entered, the loop should stop.
Your Debug Task

Why does the program stop after the first attempt even when PIN is wrong?
*/


package com.practise.controlflow;
import java.util.*;
public class ATMSystem {
	public static void main(String[] args) {

        int correctPin = 1234;
        Scanner sc = new Scanner(System.in);

        for(int i = 1; i <= 3; i++) 
        {

            System.out.println("Enter PIN:");
            int pin = sc.nextInt();

            if(pin == correctPin)
            {
                System.out.println("Access Granted");
                break;
            }
            
            System.out.println("Wrong PIN"); 
        }
       
    }
}
