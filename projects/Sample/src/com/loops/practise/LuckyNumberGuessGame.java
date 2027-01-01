/*2. Lucky Number Guess Game

Program has a lucky number = 7

User keeps guessing until correct.

Example

Enter number:
4

Wrong guess!

Enter number:
7

Correct! You guessed the lucky number.*/
package com.loops.practise;
import java.util.*;
public class LuckyNumberGuessGame {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		// TODO Auto-generated method stub
		int luckyNumber=333;
		System.out.println("Enter a number: ");
		int guessNumber=sc.nextInt();
		while(guessNumber != luckyNumber)
		{
			System.out.println("Try Again.");
			guessNumber=sc.nextInt();
			
		}
System.out.println("YOU WON!!");
	}

}
