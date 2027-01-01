package com.kodewala.exceptionhandling.finallyblock;

public class ExceptionRaisedButNotHandled {

	public static void main(String[] args) {
		try
		{
			System.out.println("try");
			System.out.println("Inside Try");
			System.out.println("hello world..");
			//System.out.println(10/0);
			
			
		}
		catch (NullPointerException e) 
		{

          System.err.println("Exception caught.");
          System.out.println(10/0);
		}
		
		finally
		{
			System.out.println("finally.");
		}
		System.out.println("Aman Aayush...");

	}

}
