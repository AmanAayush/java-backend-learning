package com.kodewala.linkedhashset.day1;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class ElectronicItemsDriver {

	public static void main(String[] args) {
		LinkedHashSet<String> electronics = new LinkedHashSet<>();
		electronics.add("Smartphone");
		electronics.add("Laptop");
		electronics.add("Smartphone");
		electronics.add("Smartwatch");
		electronics.add("LED TV");
		electronics.add("Earbuds");
		electronics.add("Refrigetor");
		electronics.add("Hitachi AC");
		System.out.println("Items are:");
		Iterator<String> itr= electronics.iterator();
		while(itr.hasNext())
			
		{
			System.out.println(itr.next());
			
			
		}
		System.out.println("Does the Set contains Laptop? "+electronics.contains("Laptop"));
		electronics.remove("Smartphone");
		System.out.println("\nAfter removing Smartphone,remaining elements are: ");
		Iterator<String> itr1= electronics.iterator();
     for(int i=0;i<=electronics.size()-1;i++)
     {
    	 System.out.println(itr1.next());
     }
		

	}

}
