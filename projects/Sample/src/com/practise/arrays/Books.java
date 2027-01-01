/*Declare two arrays:one for storing the book titles and the other for storing their prices.*/
package com.practise.arrays;

public class Books {

	public static void main(String[] args) {
		
		String[] bookNames = {
		    "The Great Gatsby",
		    "To Kill a Mockingbird",
		    "1984",
		    "The Catcher in the Rye",
		    "The Hobbit",
		    "Fahrenheit 451",
		    "Pride and Prejudice",
		    "The Book Thief",
		    "Animal Farm",
		    "Brave New World"
		};

		double[] bookPrices = {
		    15.99, 
		    12.50, 
		    10.99, 
		    14.25, 
		    18.00, 
		    11.75, 
		    9.99, 
		    16.50, 
		    8.95, 
		    13.40
		};

		for(int i=0;i<bookNames.length;i++)
		{
			System.out.println("Books at index ["+i+"] : "+bookNames[i]+",Price: "+bookPrices[i]);
		}
	}

}
