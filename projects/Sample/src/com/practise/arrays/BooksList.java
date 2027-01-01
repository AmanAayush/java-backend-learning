/*Print the list of Books with their titles and prices in a formatted manner.*/

package com.practise.arrays;

public class BooksList {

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
			System.out.println("--------------------------------------------------");
			System.out.println("Index\tBook Title\t\t\tPrice");
			System.out.println("--------------------------------------------------");

			for(int i=0;i<bookNames.length;i++)
			{
				System.out.println(i + "\t" + bookNames[i] + "\t\tRs. " + bookPrices[i]);
			}
	}

}
