package com.collectionfw.linkedlist.day2;

import java.util.Iterator;
import java.util.LinkedList;

public class IteratorDriver {

	public static void main(String[] args) {
		LinkedList<String> str=new LinkedList<>();
		str.add("Patiala");
		str.add("Kashmir");
		str.add("GKP");
		str.add("Bangaluru");
		str.add("Amabala");
		str.add("Chandigarh");
		str.add("Pune");
		str.add("HYD");
		str.add("Chennai");
		
		Iterator<String> itr=str.iterator();
		while(itr.hasNext())
		{
			
			String element=itr.next();
			System.out.println(element);
			
		}
		

	}

}
