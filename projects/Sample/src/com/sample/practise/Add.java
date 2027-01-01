package com.sample.practise;
import java.util.*;
public class Add {
	public static int addThreeNumbers(int num1,int num2,int num3)
	{
		int total=num1+num2+num3;
		return total;
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your first Number = ");
int num1=sc.nextInt();
System.out.print("Enter your Second Number = ");
int num2=sc.nextInt();
System.out.print("Enter your Third Number = ");
int num3=sc.nextInt();
int totalSum=Add.addThreeNumbers(num1,num2,num3);
System.out.println("Total Sum= "+totalSum);

	}

}
