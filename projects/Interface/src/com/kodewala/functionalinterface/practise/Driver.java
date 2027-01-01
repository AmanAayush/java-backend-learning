package com.kodewala.functionalinterface.practise;
@FunctionalInterface // Annoataion to check wheather the rules followed for Functional interface or not.
interface IPayment
{
	void pay(); //SAM
	 public default void settle()
	{
		
	}
			
	
}
public class Driver {

	public static void main(String[] args) {
		
	}

}
