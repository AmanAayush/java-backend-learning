package com.kodewala.c.fw.day2;

import java.util.*;

public class Driver2 {

	public static void main(String[] args) {
		ArrayList<Integer> nums=new ArrayList<>();
		nums.add(20);
		nums.add(19);
		nums.add(18);
		nums.add(11);
		nums.add(29);
		nums.add(3);
		nums.add(20);
		nums.add(0);
		nums.add(11);
		nums.add(20);
		nums.add(17);
		nums.add(18);
		nums.add(24);
		nums.add(22);
		nums.add(21);
		nums.add(20);
		nums.add(31);
		nums.add(17);
		nums.add(2003);
		nums.add(2911);
		System.out.println("Elements are:");
		for(int i=0;i<nums.size();i++)
		{
			System.out.println(nums.get(i));
		}
        
		//Removing all even Integers.
		Iterator<Integer> itr=nums.iterator();
		System.out.println("Elements after removing even numbers:");
		while(itr.hasNext())
		{
			int n=itr.next();
			if(n%2==0)
			{
				itr.remove();
			}
			
		}
		System.out.println(nums);
		
		//Remove all numbers greater than 50.
		Iterator<Integer> itr2=nums.iterator();
		System.out.println("Elements after removing greater than 50:");
		while(itr2.hasNext())
		{
			int n=itr2.next();
			if(n>50)
			{
				itr2.remove();
			}
			
		}
		System.out.println(nums);
		
		//Remove all negative numbers
		Iterator<Integer> itr3=nums.iterator();
		System.out.println("After removing all negative numbers:");
		boolean isNegative=false;
		while(itr3.hasNext())
		{
			int n=itr3.next();
			if(n<0)
			{
				itr3.remove();
				isNegative=true;
			}
			
		}
		if(isNegative)
		{
			System.out.println(nums);
		}
		else
		{
			System.err.println("No -ve elements available.");
		}
		
		//Remove duplicate Integers.
	for(int i=0;i<nums.size();i++)
	{
		for(int j=i+1;j<nums.size();j++)
		{
		if(nums.get(i).equals(nums.get(j)))
		{
			nums.remove(j);
		}
	    }
	}
	System.out.println("After Removing duplicate elements:"+nums);
// Find the second largest element.
	Iterator<Integer> itr1=nums.iterator();
	int largest=itr1.next();
	int secondLargest=Integer.MIN_VALUE;
	while(itr1.hasNext())
	{
		int n=itr1.next();
		if(n>largest)
		{
			secondLargest=largest;
			largest=n;
			
		}
		else if(n > secondLargest)
		{
			secondLargest=n;
			
		}
		
	}
	System.out.println("Largest:"+largest);
	System.out.println("Second Largest:"+secondLargest);
}
}
