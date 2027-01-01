/*Create a product parent class with fields like name and price.
 * Inherit ElectronicsProduct and ClothingProduct,overriding a applyDiscount() method.*/
package com.oops.inheritance;

class Product
{
	String productName;
	double price;
	boolean isSale;
	Product(String productName,
	double price,boolean isSale)
	{
		this.productName=productName;
		this.price=price;
		this.isSale=isSale;
	}
	public void applyDiscount()
	{
		System.out.println("Calculating Discount on Your Product..");
	}
}



class ElectronicProduct extends Product
{
	double discountRate;
	ElectronicProduct(String productName,
			double price,boolean isSale,double discountRate)
	{
		super(productName,price,isSale);
		this.discountRate=discountRate;
	}
	@Override
	public void applyDiscount()
	{
		double discount=(discountRate/100)*price;
		double discountedPrice=price-discount;
		if(isSale==true)
		{
			System.out.println("You will be getting your Electronic Product ("+productName+") at a discount Rate of "+discountRate+"%.");
			System.out.println("New Price is :₹"+discountedPrice);
		}
		else
		{
			System.out.println("No Sale currently!!0% Discount.");
			System.out.println("You will be getting your Electronic Product at the same prize ₹ "+price);
		}
		System.out.println();
	}
}
class ClothingProduct extends Product
{
	double discountRate;
	ClothingProduct(String productName,
			double price,boolean isSale,double discountRate)
	{
		super(productName,price,isSale);
		this.discountRate=discountRate;
	}
	@Override
	public void applyDiscount()
	
	{
		double discount=(discountRate/100)*price;
		double discountedPrice=price-discount;
		if(isSale==true && price>=500)
		{
			System.out.println("You will be getting your Clothing Product ("+productName+") at a discount Rate of "+discountRate+"%.");
			System.out.println("New Price is :₹"+discountedPrice);
		}
		else
		{
			System.out.println("No Sale currently!!0% Discount.");
			System.out.println("You will be getting your Clothing Product("+productName+") at the same prize ₹ "+price);
		}
		System.out.println();
	}
}

public class ECommerceSystem {

	public static void main(String[] args) {
		Product product1=new ElectronicProduct("Godrej,5 star Refreigetor,185L",27500,true,20);//Parent class is reffering child class Object.
		Product product4=new ElectronicProduct("Hitachi,3 star AC,1.5",47500,false,0);
		Product product2=new  ClothingProduct("The Indian Garage,Shirt,XL",750,false,0);
		
		product1.applyDiscount();
		product2.applyDiscount();
		
		product4.applyDiscount();

	}

}
