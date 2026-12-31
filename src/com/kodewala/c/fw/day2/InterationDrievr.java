package com.kodewala.c.fw.day2;
import java.util.*;
public class InterationDrievr {
    public static void main(String[] args) {
		
    	ArrayList<String> name=new ArrayList<String>();
    	name.add("Aman Aayush");
    	name.add("Shantanu");
    	name.add("Deepak Ydv");
    	name.add("Atul");
    	name.add("Keshav");
    	name.add("Shree");
    	name.add("Divreet");
    	name.add("Gaytri");
    	name.add("Chhahat");
    	name.add("Kanika");
    	
    	//for loop
    	for(int i=0;i<name.size();i++)
    	{
    		
    		String element=name.get(i);
    
    		System.out.println("Logic 1 inside for loop.");
    		if(element.startsWith("G"))
    		{
    			System.out.println(element);
    		}
    		System.out.println("Logic 2  inside for lop.");
    		if(element.startsWith("G"))
    		{
    			System.out.println(element.toUpperCase());
    		}	
	}
    	//for each loop
    	for(String element : name)
    	{
    		System.out.println(element);
    	}
    	
    	//iterator
  	Iterator<String> itr = name.iterator();
    	System.out.println("Using iterator::::::");
    	while(itr.hasNext())
    	{
    		String element=(String)itr.next();
    		System.out.println(element);
    	}
    	

	
	}
}
