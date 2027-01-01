/*Challenge 1 — Product sorting

Create a custom Product class implementing Comparable.

Attributes:
- productId
- productName
- price
Requirements:
- Store products in TreeSet.
- Sort products by productName.
- Print all products.*/
package com.kodewala.collectionfw.treeset;

import java.util.Iterator;
import java.util.TreeSet;

class Product implements Comparable<Product>
{
	String productID;
	String productName;
	double price ;
	Product(String productID,String productName,double price)
	{
		this.productID=productID;
		this.productName=productName;
		this.price=price;
	}
	@Override
	public int compareTo(Product o) {
		
		return this.productName.compareTo(o.productName);
	}
	@Override
	public String toString()
	{
		return "Product ID: "+productID+ ",Name: "+productName+ ",Price:₹"+price;
	}
}
public class ProductSortingDriver {

	public static void main(String[] args) {
		TreeSet<Product> set=new TreeSet<>();
		set.add(new Product("PRD-101","Wireless Mechanical Keyboard",4599.50));
		set.add(new Product("PRD-102", "Noise Cancelling Headphones", 8999.00));
		set.add(new Product("PRD-103", "USB-C Fast Charging Hub", 1499.75));
		set.add(new Product("PRD-104", "Ergonomic Gaming Mouse", 2250.00));
		set.add(new Product("PRD-105", "27-Inch 4K Monitor", 24999.99));
		
             Iterator<Product> itr = set.iterator();
               while(itr.hasNext())
               {
	System.out.println(itr.next());
               }
	}

}
