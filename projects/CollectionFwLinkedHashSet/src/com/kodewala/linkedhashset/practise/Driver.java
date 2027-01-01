/*Challenge 1

Remove an element and insert it again. Observe its position in the iteration order.

Understand how insertion order changes after removal and reinsertion.*/
package com.kodewala.linkedhashset.practise;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class Driver {

	public static void main(String[] args)
	{
		LinkedHashSet<String> set=new LinkedHashSet<>();
		set.add("Constructor");
		set.add("String");
		set.add("SCP");
		set.add("OOPs");
		set.add("Interface");
		set.add("Exception Handling");
		System.out.println("Java Bsic Topic Names:-");
		Iterator<String> itr= set.iterator();
		while(itr.hasNext())
		{
			String topicName=itr.next();
			System.out.println(topicName);
		}
		 set.remove("SCP");
		System.out.println( "\nAfter removing one element:");
		 Iterator<String> itr1= set.iterator();
		while(itr1.hasNext())
		{
			String topicName= itr1.next();
			System.out.println(topicName);
		}
		
		set.add("SCP");
		System.out.println( "\nAfter adding same element:");
		 Iterator<String> itr2= set.iterator();
		while(itr2.hasNext())
		{
			String topicName= itr2.next();
			System.out.println(topicName);
		}
		
		
	}

}
