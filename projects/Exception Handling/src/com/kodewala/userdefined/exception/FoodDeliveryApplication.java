/*Scenario

Customer places order.

Custom Exception
RestaurantClosedException
Condition

Restaurant is closed.

Output
Restaurant is Closed.*/
package com.kodewala.userdefined.exception;
class RestaurantClosedException extends Exception
{
	String message;
	RestaurantClosedException(String message)
	{
		super(message);
	}
}
public class FoodDeliveryApplication {
boolean isOpen;
FoodDeliveryApplication(boolean isOpen)
{
	this.isOpen=isOpen;
}
public void placeOrder() throws RestaurantClosedException
{
	if(isOpen==false)
	{
		throw new RestaurantClosedException("Restaurant is Closed.");
	}
	else
	{
		System.out.println("We've received your order."+" Arriving in 35 minutes.");
	}
}
	public static void main(String[] args) {
		FoodDeliveryApplication  order=new FoodDeliveryApplication (false);
		FoodDeliveryApplication  order2=new FoodDeliveryApplication (true);
		try
		{
			order.placeOrder();
		}
		catch(RestaurantClosedException e)
		{
			System.err.println(e.getMessage());
			
		}
		try
		{
			order2.placeOrder();
		}
		catch(RestaurantClosedException e)
		{
			System.err.println(e.getMessage());
			
		}

	}

}
