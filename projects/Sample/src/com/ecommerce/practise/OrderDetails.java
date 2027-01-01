/*Develop a program to manage orders for 10 Customers in an ecoomerce System.
 * Requirements:-
 * 1.Crete an Order Class with the following attributes:
 *  a.orderID
 *   b.customerID
 *    c.customerName
 *     d.productName
 *      e.quantity
 *       f.orderStatus
   2.Implement constructor concepts:
      -default       constructor
      -Parameterized constructor 
      Use Proper Java Naming Conventions.*/

package com.ecommerce.practise;

public class OrderDetails {
	String orderID;
	String customerID;
	String customerName;
	String productName;
	int quantity;
	double price;
	String orderStatus;
	
	// Parametirezed Constructor
	
	OrderDetails(String _orderID,String _customerID,String _customerName,String _productName,int _quantity,double _price,String _orderStatus)
	{
		 orderID=_orderID;
		 customerID=_customerID;
		 customerName=_customerName;
		 productName=_productName;
		 
		 quantity=_quantity;
		 price=_price;
		 
		 orderStatus=_orderStatus;
		
	}
	OrderDetails() // Default Constructor
	{
		
	}

	
}
