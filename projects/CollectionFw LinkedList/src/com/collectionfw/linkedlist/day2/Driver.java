package com.collectionfw.linkedlist.day2;

import java.util.LinkedList;

public class Driver {

	public static void main(String[] args) {
		LinkedList<String> l= new LinkedList<>();
		l.add("Geeks");
		l.add("Geeks");
		l.add(1,"For");
		
		for(int i=0;i<l.size();i++)
		{
			System.out.println(l.get(i)+" ");
		}
	}

}
