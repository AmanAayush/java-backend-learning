/*Create one Functional Interface:

interface Calculator
{
    int calculate(int a, int b);
}

Implement:

Addition
Subtraction
Multiplication
Division

using four different lambda expressions.

Expected:

Calculator add=(a,b)->a+b;
Calculator sub=(a,b)->a-b;
Calculator mul=(a,b)->a*b;
Calculator div=(a,b)->a/b;*/
package com.kodewala.functionalinterface.practise;

@FunctionalInterface
interface ICalculator
{
    int calculate(int a, int b);
}
public class CalculatorApplicationUsingLambda {

	public static void main(String[] args) {
		ICalculator add=(a,b)->a+b;
		System.out.println("Sum of two numbers a & b is: "+add.calculate(25, 75));
		System.out.println();
		ICalculator sub=(a,b)->a-b;
		System.out.println("Subtraction of two numbers a & b is: "+sub.calculate(205, 75));
		System.out.println();
		ICalculator mul=(a,b)->a*b;
		System.out.println("Multiplication of two numbers a & b is: "+mul.calculate(25, 75));
		System.out.println();
		ICalculator div=(a,b)->a/b;
		System.out.println("Quotient of a/b : "+div.calculate(250, 75));
		System.out.println();

	}

}
