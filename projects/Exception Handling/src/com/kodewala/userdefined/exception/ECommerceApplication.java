/*4. E-Commerce Application
Scenario:-
Customer orders a product.

Custom Exception
OutOfStockException

Condition
Product quantity is 0.

Example:-
Laptop Quantity = 0
Output
Product Out Of Stock.*/
package com.kodewala.userdefined.exception;
class OutOfStockException extends Exception
{
	OutOfStockException(String message)
	{
		super(message);
	}
}
public class ECommerceApplication {
      int quantity;
      ECommerceApplication(int quantity)
      {
    	  this.quantity=quantity;
      }
	public static void main(String[] args) 
	{
		ECommerceApplication product=new ECommerceApplication(0);
		try
		{
			if(product.quantity==0)
			{
				throw new OutOfStockException("Product Out Of Stock.");
			}
			else
			{
				System.out.println("Place Order.");
			}
		}
		catch (OutOfStockException e) {
			System.err.println(e.getMessage());
		}

	}

}
