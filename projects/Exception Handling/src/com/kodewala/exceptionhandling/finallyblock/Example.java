package com.kodewala.exceptionhandling.finallyblock;

public class Example {

	public static void main(String[] args) {
	try
	{
		System.out.println("try");
		System.out.println(10/0);
	}
	catch (ArithmeticException e) {
		System.err.println("exception caught");
	}
	finally {
		System.out.println("finally.");
	}
	}

}
