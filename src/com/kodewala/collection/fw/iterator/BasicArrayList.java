/*🟢 Level 1: Basic ArrayList (Warm-up)
Create an ArrayList<Integer> and add 10 numbers.
Print all elements using:
for loop
enhanced for loop
Iterator
Print the size of the ArrayList.
Print the first and last element.
Replace the third element with another value.
Check whether a particular element exists (contains()).
Remove an element by index.
Remove an element by value.
Clear the list.
Check whether the list is empty.*/
package com.kodewala.collection.fw.iterator;
import java.util.*;
public class BasicArrayList 
{
   public static void main(String[] args) 
   {
	ArrayList<Integer> nums=new ArrayList<Integer>();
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
	//for loop
	for(int i=0;i<nums.size();i++)
	{
		int n=nums.get(i);
		System.out.println(n);
		
	}
	//enhanced for loop
	System.out.println("Using enhanced for loop");
	for(Integer n:nums)
	{
		System.out.println(n);
	}
	
	//iterator

	Iterator<Integer> itr=nums.iterator();
	System.out.println("Using Iterator::::");
	while(itr.hasNext())
	{
		int element=(int)itr.next();
		System.out.println(element);
		
	}
	
	System.out.println("Size of the ArrayList is:"+nums.size());
	System.out.println("First element is:"+nums.get(0));
	System.out.println("Last element is:"+nums.get(nums.size()-1));
	nums.set(2, 29);
	System.out.println("Elemets after Replacing Third value is: "+nums);
	System.out.println(nums.contains(29));
	nums.remove(9);
	System.out.println("Elements after removed by Index Value:"+nums);
	nums.remove(Integer.valueOf(8));
	System.out.println("Elements after removed by Value:"+nums);
	nums.clear();
	System.out.println("My ArrayList Empty Status:"+nums.isEmpty());
	
	

}
}
