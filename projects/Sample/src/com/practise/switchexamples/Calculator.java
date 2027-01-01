/*
Make a simple calculator using switch.

Options:

1 Addition
2 Subtraction
3 Multiplication
4 Division
 */

package com.practise.switchexamples;
import java.util.*;
public class Calculator {

	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		while(true)
		{
System.out.println("----CALCULATOR----");
System.out.println("\n1.Addition");
System.out.println("2.Subtraction");
System.out.println("3.Multiplication");
System.out.println("4.Division");
System.out.println("Enter Your Choice(1 to 4): ");
int choice=sc.nextInt();
switch (choice) {
case 1:
{
	System.out.println("\n--ADDITION--");
	int a,b,total;
	System.out.println("Enter Your First Number: ");
	a=sc.nextInt();
	
	System.out.println("Enter Your second Number: ");
	b=sc.nextInt();
	
    total=a+b;
	System.out.println("Sum = "+total);
}
	break;
case 2:
{
	System.out.println("\n--SUBTRACTION--");
	int a,b,c;
	System.out.println("Enter Your First Number: ");
	a=sc.nextInt();
	
	System.out.println("Enter Your second Number: ");
	b=sc.nextInt();
	
    c=a-b;
	System.out.println("Sub = "+c);
}
	break;
case 3:
{
	System.out.println("\n--MULTIPLICATION--");
	int e,f,mul;
	System.out.println("Enter Your First Number: ");
	e=sc.nextInt();
	System.out.println("Enter Your second Number: ");
	f=sc.nextInt();
    mul=e*f;
	System.out.println("Multiply = "+mul);
}
	break;
case 4:
{
	System.out.println("\n--DIVISION--");
	int dividend,divisor;
	double quotient;
	System.out.println("Enter Dividend: ");
	dividend=sc.nextInt();
	System.out.println("Enter Divisor: ");
	divisor=sc.nextInt();
    quotient=dividend/divisor;
	System.out.println("Quotient = "+quotient);
}
	break;
	

default:
	System.out.println("Invalid Input.");
	break;
}
System.out.println("\nDo you want to continue?");
System.out.println("1.Yes");
System.out.println("2.No");
int continueChoice=sc.nextInt();
if(continueChoice == 2)
{
	System.out.println("Calculator Closed.");
	break;
}
		}
	}

}
