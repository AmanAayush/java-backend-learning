/*Initialize the arrays with some sample book titles and prices.*/
package com.practise.arrays;

public class BooksTitleAndPrices {

	public static void main(String[] args) {
		
String booksTitle[]= {"The Great Gatsby",
	    "To Kill a Mockingbird",
	    "1984",
	    "The Catcher in the Rye",
	    "The Hobbit",
	    "Fahrenheit 451",
	    "Pride and Prejudice",
	    "The Book Thief",
	    "Animal Farm",
	    "Brave New World"};
double booksPrices[]= {155.99, 
	    120.50, 
	    105.99, 
	    148.25, 
	    187.00, 
	    110.75, 
	    290.99, 
	    165.50, 
	    388.95, 
	    213.40};

		int maxPrice=0;
		for(int i =0;i<booksPrices.length;i++)
		{
			System.out.println("Book at index ["+i+"]: "+booksTitle[i]+",Price is Rs. "+booksPrices[i]);
			if(booksPrices[i]>booksPrices[maxPrice])
			{
				maxPrice=i;
				
			}
			
		}
		System.out.println("\nThe Book with highest prize is : "+booksTitle[maxPrice]+",at a Price of Rs. "+booksPrices[maxPrice]);
		
	}

}
