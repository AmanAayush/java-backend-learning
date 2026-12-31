/*Practice Exercise (Highly Recommended)

Since you've been learning by writing code, try this yourself:

ArrayList<String> fruits = new ArrayList<>();

fruits.add("Apple");
fruits.add("Banana");
fruits.add("Mango");
fruits.add("Orange");

Your tasks are:

Create an Iterator<String>.
Print all the fruits using a while loop and hasNext().
Print only fruits whose name starts with "M".
Use remove() through the iterator to remove "Banana" while traversing.
Observe the list before and after removal.

Once you're comfortable with Iterator, the next concept to learn is ListIterator. It builds on everything you've learned here 
by allowing forward and backward traversal, element replacement, and insertion during iteration.*/


package com.kodewala.collection.fw.iterator;
import java.util.*;
public class Driver {
public static void main(String[] args) {
	ArrayList<String> fruits = new ArrayList<>();

	fruits.add("Apple");
	fruits.add("Banana");
	fruits.add("Mango");
	fruits.add("Orange");
	
	
	 Iterator<String> itr=fruits.iterator();
	 while(itr.hasNext())
	 {
		 String element=itr.next();
		 System.out.println(element);
		 
		
		 
		 if(element.startsWith("M"))
		 {
			 System.out.println("Element name starts with 'M' "+element);
		 }
		 if(element.equals("Banana"))
		 {
			 itr.remove();
		 }
		 
	 }
	 System.out.println("Elements name after removing 'Banana': "+fruits);
}
}
