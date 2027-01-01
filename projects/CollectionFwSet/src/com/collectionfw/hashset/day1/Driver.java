package com.collectionfw.hashset.day1;

import java.util.*;


public class Driver {

	public static void main(String[] args) {
		HashSet<String> city =new HashSet<>(8);
		city.add("BLR");
		city.add("MUM");
		city.add("DL");
		city.add("CH");
		city.add("Pune");
		city.add("Gurugram");
		city.add("HYD");
		city.add("Patiala");
		
		System.out.println(city.contains("PTA"));
		//System.out.println("Elements are:"+city);
		
		Iterator<String> itr=city.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
			
		}
		System.out.println("BLR".hashCode());
		System.out.println("MUM".hashCode());
		System.out.println("CH".hashCode());
		System.out.println("DL".hashCode());
		System.out.println("Pune".hashCode());
		
		
		
		

	}

}
