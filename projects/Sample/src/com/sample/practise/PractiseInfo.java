package com.sample.practise;

public class PractiseInfo {
	String name="Aman Aayush";
    int accInfo=102283049;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
int a=66; int b=10; int c=90;int total;
total=a+b+c;
System.out.println("Addition is :="+total);
   System.out.println("The final result of Multiplication is = "+PractiseInfo.multiply(22,10));
   
   
	}
	static int multiply(int num1,int num2)
	{
		int mult=num1*num2;
		return mult;
	}
	
	int div(int dividend,int divisor)//Default method
	{
		int quotient=dividend/divisor;
		return quotient;
	}

}
