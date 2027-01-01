package com.constructorchaining.practise;

public class ConstructorChainThis {
	ConstructorChainThis()  // Default Constructor 1
	{
		System.out.println("Default Constructor.");
	}
	ConstructorChainThis(int x) //Constructor 2
	{
		this();//Invokes Default constructor
		System.out.println("Value of x is = "+x);
		
	}
	ConstructorChainThis(int x,int y)  // Constructor 3
	{
		this(77); // Invokes 2nd Constructor
		System.out.println("Value of x is = "+x+
				",Value of y is = "+y+
				",Value of x*y is = "+x*y);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new ConstructorChainThis(25,4);// Invokes 3rd Constructor
/* NEW Keyword automatically calls the class Constructor.*/
	}

}
