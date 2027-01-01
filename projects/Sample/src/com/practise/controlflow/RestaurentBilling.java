package com.practise.controlflow;
import java.util.Scanner;
public class RestaurentBilling {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int total = 0;

        for(int i = 1; i <= 5; i++) {

            System.out.println("Enter order amount:");
            int amount = sc.nextInt();

            if(amount == 0)
            {
                System.out.println("Order cancelled. Skipping...");
                continue;
            }

            total = total + amount;
        }

        System.out.println("Total Bill = " + total);
    }
	
}
