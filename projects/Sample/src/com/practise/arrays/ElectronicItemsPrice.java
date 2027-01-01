/*WAP to store the prices of an electronic items in an array along with their names in another array.
 * Your Task is to:-
 * 1.)Find the product with the highest price.
 * 2.)Print the name of the products and its price.*/

package com.practise.arrays;

public class ElectronicItemsPrice {

	public static void main(String[] args) {
		String itemsName[]= {"Smartphone",
				  "Laptop",
				  "Television",
				  "Digital Camera",
				  "Smartwatch",
				  "Tablet",
				  "Router",
				  "Wireless Earbuds",
				  "Gaming Console",
				  "Bluetooth Speaker"};
		int itemsPrice[]= {17999, 
				  88999, 
				  32000, 
				  5499, 
				  1200, 
				  58889,  
				  1350, 
				  1199, 
				  12250, 
				  1029};

		int highestPrice=0;
		for(int i=0;i<itemsPrice.length;i++)
		{
			if(itemsPrice[i]>itemsPrice[highestPrice])
			{
				highestPrice=i;
			}
		}
		System.out.println("The name of the Product having highest price is: "+itemsName[highestPrice]+
		                                                                                 " at a price of Rs. "+itemsPrice[highestPrice]);
	}

}
