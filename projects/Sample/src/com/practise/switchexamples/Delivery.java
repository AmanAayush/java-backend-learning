/*2️⃣ Problem Statement (Question)

WAP (Write a Program) to simulate an inventory scanning system for an electronics warehouse.

The system should scan a list of electronic products stored in an array.
While scanning:

Print which product index is currently being checked.

If a null product entry is found, display a warning message.

Immediately stop scanning further products using break.
 */
package com.practise.switchexamples;

public class Delivery {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      String[] products= { "Laptop",
    		    "Smartphone",
    		    "Television",
    		    null,
    		    "Washing Machine",
    		    "Microwave Oven",
    		    null,
    		    "Bluetooth Speaker",
    		    "Digital Camera",
    		    "Tablet"};
      for (int index=0;index<products.length;index++)
      {
    	  System.out.println("Executing Loop: "+index+"Time.");
    	  String currentProduct=products[index];
    	  if(currentProduct==null)
    	  {
    		  System.out.println("Null Product Found.......WARNING.");
    		  //continue;
    		  break;
    	  }
    	  
      }
	}

}
