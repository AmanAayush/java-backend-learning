package com.constructorchaining.practise;

public class ChainingThis 
{
	 ChainingThis()
	 {
		 this(5);
		 System.out.println("Default Constructor.");
	 }
	 ChainingThis(int x)
	 {
		this(25,25) ;
		System.out.println("Value of x is : "+x);
	 }
	 ChainingThis(int x, int y)
	 
	 {
		 System.out.println("Value of x is = "+x+
		 		",Value of y is =" +y+
		 		",Value of x*y is = "+x*y);
		 
	 }
	public static void main(String[] args) 
	{
		new ChainingThis();
		
	}

}
