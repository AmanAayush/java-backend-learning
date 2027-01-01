/*WAP to count the total number of products in an array,excluding thosen starts with "Apple" .
 * Use the continue statement to skip the iteration for products starting with "Apple".
 *  Print the total count for products.*/

package com.loops.practise;

public class ContinueExample {
	
	    public static void main(String[] args) {
	        String[] products = {
	    "Apple iPhone 15",
	    "Apple iPhone 14 Pro",
	    "Apple iPhone SE",
	    "Samsung Galaxy S23",
	    "Samsung Galaxy Z Fold5",
	    "OnePlus 11",
	    "Apple 16e","Apple 13 pro max",
	    "OnePlus Nord CE 3",
	    "Xiaomi Redmi Note 12",
	    "Google Pixel 8",
	    "Vivo V29"
	};
	int totalProducts=0;
	        
	        for(int i=0;i<products.length;i++)
	        {
	            System.out.println("Loop executing "+i+" time.");
	            products[i]=products[i].toLowerCase();
	            if(products[i].startsWith("apple"))
	            {
	                System.out.println("\nItem start with Apple found at "+i+" index");
	                continue;
	            }
	            totalProducts++;
	            
	            System.out.println(products[i]);
	            
	        }
	       System.out.println("\nTotal Number of Products is : "+totalProducts);
	    }
	
}

