package com.kodewala.strings;

public class Driver {

	public static void main(String[] args) {
		System.out.println("START of main()");
		
		
		String name=null;
		try {
			System.out.println("START of try block....");
			System.out.println(name.length());
			System.out.println("END of try block....");
		} catch (Exception e) {
			
			System.err.println("Exception Caught....");
		}
		
		
		System.out.println("END of main()");

	}

}
