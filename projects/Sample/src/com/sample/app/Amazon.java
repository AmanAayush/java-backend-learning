/*WAP to create an order for amazon e-commerce platform using 5 attributes  given below:-
 * - Order ID
 * - Order Status
 * - Item
 * - Qty
 * - price etc..
 * I need to create 5 orders .
 * NOTE:- 
 * 1.Use Proper Java Naming Conventions. 
 * 2.Make use of Constructors.*/
package com.sample.app;

public class Amazon {
	
	String orderID;
	String orderStatus;
	String itemName;
	int qty;
	double price;
	Amazon(String _orderID,String _orderStatus,String _itemName,int _qty ,double _amount)
	{
		orderID=_orderID;
		orderStatus=_orderStatus;
		itemName=_itemName;
		qty=_qty;
		price=_amount;
		
	}

}
