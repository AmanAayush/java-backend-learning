package com.kodewala.strings;

public class Driver2 {

	public static void main(String[] args) {
		int amount=100;
		try {
		int result =amount/0;
		System.out.println(result);
		}
		catch(ArithmeticException e)
		{
		System.err.println("Exception caught....");	
		}
		
	}

}
