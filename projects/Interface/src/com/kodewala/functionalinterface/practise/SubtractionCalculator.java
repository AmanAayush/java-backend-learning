package com.kodewala.functionalinterface.practise;
@FunctionalInterface
interface ISubCal
{
	int doSub(int a, int b);
}
public class SubtractionCalculator {

	public static void main(String[] args) {
		
		ISubCal cal =(a,b)-> a-b;
		System.out.println("Sub = "+cal.doSub(55, 44));
	}

}
