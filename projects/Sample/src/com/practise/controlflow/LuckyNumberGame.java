package com.practise.controlflow;
import java.util.*;
public class LuckyNumberGame {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("-----WELCOME TO GUESSING GAME-----");
int luckyNumber=333;
int userInputGuess;
Scanner sc=new Scanner(System.in);
System.out.println("\nHeyy User!!Please Enter a Number....");
userInputGuess=sc.nextInt();
while(userInputGuess != luckyNumber)
{
	System.out.println("SORRY!!Try Again.");
	userInputGuess = sc.nextInt();
}
System.out.println("CONGRATULATIONS!!You Won.");
sc.close();


	}

}
