/*Challenge 3 — ClassCastException

Create a custom class without implementing Comparable.

Requirements:
- Insert its objects into TreeSet.
- Observe the exception.
- Understand exactly when the exception occurs.*/
package com.kodewala.collectionfw.treeset;

import java.util.Iterator;
import java.util.TreeSet;

class FoodOrder
{
	String itemName;
	public FoodOrder(String itemName) {
		this.itemName=itemName;
	}
	
	@Override
	public String toString()
	{
		return "Food Item Name: "+itemName;
	}
}
public class Driver {

	public static void main(String[] args) {
		TreeSet<FoodOrder> set= new TreeSet<>();
		set.add(new FoodOrder("1 KG Ambur Biryani"));
		set.add(new FoodOrder("Lapinnoz Pizza"));
		set.add(new FoodOrder("1-Cold Coffee + 1 Chicken Tikka Burger "));
		set.add(new FoodOrder("1 Kg Kaju Katli"));
		set.add(new FoodOrder("North Indian Deluxe Veg Thali"));
		Iterator<FoodOrder> itr=set.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		

	}

}
