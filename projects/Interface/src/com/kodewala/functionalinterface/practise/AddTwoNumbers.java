package com.kodewala.functionalinterface.practise;

interface ICalc
{
	void add (int a,int b);
}
public class AddTwoNumbers implements ICalc {

	
	public static void main(String[] args) {
ICalc cal=new AddTwoNumbers();
cal.add(60, 40);

	}

	@Override
	public void add(int a, int b) {

int sum=a+b;
System.out.println("Sum of two numbers is: "+sum);
		
	}

}
