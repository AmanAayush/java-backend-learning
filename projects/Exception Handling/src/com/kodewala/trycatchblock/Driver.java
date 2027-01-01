package com.kodewala.trycatchblock;

public class Driver {

	public static void main(String[] args) {
		System.out.println("START of Main....");
		try
		{
			
		String name=args[0];
		
		name=null;
		int length=name.length();
		System.out.println(length);
		}
		
		catch(ArrayIndexOutOfBoundsException e)
		{
			e.printStackTrace();
			System.err.println("Name is not Provided.");
		}
		catch (NullPointerException e) 
		{
			e.printStackTrace();
			System.err.println("Name is Null.");
		}
		catch (Exception e) {
			System.out.println("Unknow Exception Caught.");
		}
		System.out.println("END of Main...");

	}

}
