package com.kodewala.functionalinterface.practise;
interface Calculator
{
	int doCalculation(int a,int b);//SAM
}

public class AdditionUsingFunctionalInterface
{

	
	public static void main(String[] args) {
		Calculator calc=(a,b)->  a+b;
		
		
		
		System.out.println("Sum is = "+calc.doCalculation(26,14));
	}

}
