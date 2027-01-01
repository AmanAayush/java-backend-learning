/*3. Count Digits of a Number

User enters a number.

Example

Input:
45892

Output

Total digits = 5

Hint: Use while loop with 10.*/
package com.loops.practise;

import java.util.Scanner;

public class CountDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
System.out.println("Enter a Number : ");
int num=sc.nextInt();
int count=0;
while(num != 0)
{
	num=num/10;
	count++;
}
System.out.println("Number of digits in a number : "+count);
	}

}
