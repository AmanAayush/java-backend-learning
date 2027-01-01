/*3. Company Employee Salary Sum

A company has 10 employees.
Each employee enters their salary.

Task

Calculate total salary paid by company

Example

Input:
10 salaries

Output:
Total Salary = XXXXX*/
package com.loops.practise;

import java.util.Scanner;

public class Employee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int totalSalary=0;
		for(int i=1;i<=10;i++)
		{
			System.out.println("Please enter the salary of "+i+"st" +" employee: Rs. ");
			int salary=sc.nextInt();
			totalSalary=totalSalary+salary;
		}
		System.out.println("\nThe total Salary of 10 employess are:Rs. "+totalSalary);

	}

}
