package com.kodewala.collection.fw.Day1.arraylist;
import java.util.*;
public class CollectionExample 
{
public static void main(String[] args) 
{
	//Creating an Array object.
	int arr[]=new int[] {21,34,56,77};
	//Creating an Vector object.
	Vector<Integer> v=new Vector<> ();
	//Creating an Hashtable object.
	Hashtable<Integer,String> h=new Hashtable<>();	
	//Adding elementys to the Vector
	v.add(1);
	v.add(2);
	
	//Adding elements to the Hashtable.
	   //h.put(key,value)
	/*
	 * Key            Value
	  ------------------------
	    1   --->    Aman
	    2   --->    Aayush
	 */
	
	
	h.put(1, "Aman");
	h.put(2, "Aayush");
	h.put(3, "Ablowal Road,Adarsh Colony,Near Gurudwara,Patiala,Punjab");
	System.out.println(arr[0]);
	try
	{
	System.out.println(v.get(2));
	}
	catch (Exception e) {
		System.err.println("Exception Caught in Vector.");
		e.printStackTrace();
	}
	System.out.println(h.get(1));
	System.out.println(h.get(2));
	System.out.println(h.get(3));
	
	
}
}
