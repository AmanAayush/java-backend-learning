/*🟡 Level 2: Iterator Practice
Print all elements using Iterator.
Print only even numbers.
Print only odd numbers.
Remove all even numbers using Iterator.
Remove all numbers greater than 50.
Count how many elements are present using only Iterator.
Find the maximum element using only Iterator.
Find the minimum element using only Iterator.
Find the sum of all elements using Iterator.
Find the average using Iterator.

Rule: Don't use get(i) in this level. Use only Iterator.*/
package com.kodewala.collection.fw.iterator;
import java.util.*;
public class IteratorPractice {
	public static void main(String[] args) {
	ArrayList<Integer> nums=new ArrayList<>();
	nums.add(1);
	nums.add(2);
	nums.add(3);
	nums.add(4);
	nums.add(5);
	nums.add(6);
	nums.add(7);
	nums.add(8);
	nums.add(9);
	nums.add(10);
	nums.add(50);
	nums.add(60);
	nums.add(70);
	
	System.out.println("Elements are:");
	Iterator<Integer> itr=nums.iterator();
	while(itr.hasNext())
	{
		int element=itr.next();
		System.out.println(element);		
	}
	System.out.println("\nEven elemets are:");
	Iterator<Integer> itr2=nums.iterator();
	while(itr2.hasNext())
	{
		int element=itr2.next();
		if(element%2==0)
		{
			System.out.println(element);
		}
	}
	System.out.println("\nOdd elemets are:");
	Iterator<Integer> itr3=nums.iterator();
	while(itr3.hasNext())
	{
		int element=itr3.next();
		if(element%2!=0)
		{
			System.out.println(element);
		}
	}
	

	
	Iterator<Integer> itr4=nums.iterator();
	while(itr4.hasNext())
	{
		int element=itr4.next();
		if(element%2==0)
		{
			itr4.remove();
			
		}
	}
	System.out.println("\nElements after removing even members: "+nums);
	
	Iterator<Integer> itr5=nums.iterator();
	while(itr5.hasNext())
	{
		int element=itr5.next();
		if(element>50)
		{
			itr5.remove();
			
		}
	}
	System.out.println("\nElements after removing greater than: "+nums);
	
	int count=0;
	Iterator<Integer> itr6=nums.iterator();
	while(itr6.hasNext())
	{
		int element=itr6.next();
		count++;
		
	}
	System.out.println("\nTotal Elements:"+count);
	
	Iterator<Integer> itr7=nums.iterator();
	int max=itr7.next();
	while(itr7.hasNext())
	{
		
		int element=itr7.next();
		if(element>max)
		{
			max=element;
		}
		
		
	}
	System.out.println("\nMax Element is:"+max);
	
	
	Iterator<Integer> itr8=nums.iterator();
	int min=itr8.next();
	while(itr8.hasNext())
	{
		
		int element=itr8.next();
		if(element<min)
		{
			min=element;
		}
		
		
	}
	System.out.println("\nMin Element is:"+min);
	
	int sum=0;
	Iterator<Integer> itr9=nums.iterator();
	while(itr9.hasNext())
	{
		
		int element=itr9.next();
		sum+=element;
			
	}
	System.out.println("\nSum:"+sum);
	
	
		int average=sum/count;
	System.out.println("\nAverage:"+average);
	

	
	}
}
	
