/*Create abstract class to calculate the price for a product and display.

-Total price

-Item name

There will be two types of products "Electronic" and "Grocery"*/
package com.oops.abstraction.kodewala;
abstract class Product
{
	String itemName;
	double price;
	Product(String itemName,
	double price)
	{
		this.itemName=itemName;
		this.price=price;
	}
	public void display()
	{
		System.out.println("Item Name: "+itemName);
		System.out.println("Total price of "+itemName+" is ₹"+calculatePrice());
	}
	public abstract double calculatePrice();
}

class Electronic extends Product
{
	Electronic(String itemName,
			double price)
	{
		super(itemName,price);
	}

	@Override
	public double calculatePrice() 
	{
		
		double gst=price*0.18;//18% GST
		return price+gst;
	}
}
class Grocery extends Product
{
	Grocery(String itemName,
			double price)
	{
		super(itemName,price);
	}

	@Override
	public double calculatePrice() 
	{
		double gst=price*0.05;// 5% GST
		return price+gst;
		
	}
}
public class ProductPrice
{

	public static void main(String[] args)
	{
		Product item1=new Electronic("Washing Machine",36000);
		Product item2=new Grocery("Custard Powder",360);
		item1.display();
		item1.calculatePrice();
		System.out.println();
		item2.display();
		item2.calculatePrice();
		
		

	}

}
