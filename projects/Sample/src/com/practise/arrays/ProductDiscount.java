/*📝 Question

Store product names and their discounts.
👉 Find:

Product with maximum discount
Print product name + discount*/


package com.practise.arrays;

public class ProductDiscount {

	public static void main(String[] args) {
		// Array to store 10 product names
		String[] productNames = {"Laptop", "Mouse", "Keyboard", "Monitor", "Chair", 
		                         "Desk", "Phone", "Tablet", "Camera", "Printer"};

		// Array to store 10 corresponding discounts
		double[] productDiscounts = {10.5, 5.0, 15.0, 20.0, 12.5, 
		                             8.0, 10.0, 15.0, 5.0, 25.0};

		int maxDiscount=0;
		for (int i =0;i<productDiscounts.length;i++)
		{
			
			if(productDiscounts[i]>productDiscounts[maxDiscount])
			{
				maxDiscount=i;
			}
		}
		System.out.println("Product Name: "+productNames[maxDiscount]+",at Max Discount of: "+productDiscounts[maxDiscount]+"%");
	
	
	
	}
	
	

}
