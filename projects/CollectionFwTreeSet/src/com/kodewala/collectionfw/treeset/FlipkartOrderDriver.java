/*In this code/example we will learn about how if a custom class will not implement Comparable
 * -interface, unable to maintain order.*/

package com.kodewala.collectionfw.treeset;

import java.util.TreeSet;

class OrderedItem implements Comparable<OrderedItem>
{
	String itemName;

	public OrderedItem(String itemName) 
	{
		this.itemName=itemName;
	}
	
	@Override
	public int compareTo(OrderedItem o)
	{
		return this.itemName.compareTo(o.itemName);
	}
	@Override
	public String toString()
	{
		return "Item Names: "+itemName;
	}
	
	
}
public class FlipkartOrderDriver {

	public static void main(String[] args) {
		TreeSet<OrderedItem> set= new TreeSet<>();
		set.add(new OrderedItem("Apple iphone 16e"));
		set.add(new OrderedItem("Afrojack-boots-men"));
		set.add(new OrderedItem("Foulchild-flared-men-blue-jeans"));
		set.add(new OrderedItem("N-j-men-checkered-casual-multicolor-shirt"));
		set.add(new OrderedItem("Lomani-el-paso-eau-de-toilette-100-ml"));
		set.add(new OrderedItem("Defeur-smoky-musk-car-perfume-gel-120g"));
		set.add(new OrderedItem("Nokia 2660 Flip 4G Volte Dual SIM keypad Phone (Blue)"));
		set.add(new OrderedItem("RIG BONE Men Cargos"));

		System.out.println(set);
	}

}
