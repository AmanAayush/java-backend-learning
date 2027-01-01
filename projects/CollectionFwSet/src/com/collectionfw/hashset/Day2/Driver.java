//Example to see Re-Hashing and shifitng of Bucket number wrt to exceeding capacity
//-from Default 16 to 32 at T.H 12 and L.F -> 0.75.
package com.collectionfw.hashset.Day2;
import java.util.*;
import java.util.HashSet;
import java.util.Set;
class SwiggyOrder
{
	String foodItem;

	public SwiggyOrder(String foodItem)
	{
		this.foodItem=foodItem;
	}

	@Override
	public int hashCode() {
		return this.foodItem.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		SwiggyOrder order= (SwiggyOrder) obj;
		return this.foodItem.equals(order.foodItem);
	}
	@Override
	public String toString()
	{
		return "Item Name:"+this.foodItem;
	}
	
	
}
public class Driver {
 public static void main(String[] args)
 {
	Set<SwiggyOrder> set = new HashSet<>();
	SwiggyOrder order1= new SwiggyOrder("1 Kg-Mutton Biryani");
	SwiggyOrder order2= new SwiggyOrder("1/2 Kg-Chicken Biryani");
	SwiggyOrder order3= new SwiggyOrder("4-Lapinozz Pizza");
	SwiggyOrder order4= new SwiggyOrder("Veg Burger");
	SwiggyOrder order5= new SwiggyOrder("₹90,North Indian Thali");
	SwiggyOrder order6= new SwiggyOrder("Deluxe North Indian Thali");
	SwiggyOrder order7= new SwiggyOrder("Chhole Bhature");
	SwiggyOrder order8= new SwiggyOrder("Cold Coffee");
	SwiggyOrder order9= new SwiggyOrder("Hyderabadi Chicken Biryani");
	SwiggyOrder order10= new SwiggyOrder("Paneer Parotha");
	SwiggyOrder order11= new SwiggyOrder("1/2 Kg Gulab Jamun");
	SwiggyOrder order12= new SwiggyOrder("Gajar Ka Halwa");
	SwiggyOrder order13=new SwiggyOrder("Hot Choclate Brownie");
	set.add(order1);
	set.add(order2);
	set.add(order3);
	set.add(order4);
	set.add(order5);
	set.add(order6);
	set.add(order7);
	set.add(order8);
	set.add(order9);
	set.add(order10);
	set.add(order11);
	set.add(order12);
	//Added later 13th element to check Re-hashing.
	set.add(order13);
	System.out.println(set);
	
	
 }	
}
