/*🟢 Level 1 – Warm-up (10 Questions)

These strengthen your ArrayList fundamentals.

Q1.

Create an ArrayList<Integer> and add 20 numbers.

Display them using:

for loop
enhanced for loop
Iterator
Q2.

Find:

size
first element
last element
Q3.

Count:

even numbers
odd numbers
Q4.

Find

sum
average
Q5.

Find

maximum
minimum
Q6.

Print only numbers divisible by

2
3
5
Q7.

Print numbers between

20 and 50
Q8.

Replace all even numbers with

0

(Hint: This one cannot be done using Iterator alone. Think about why.)

Q9.

Count how many numbers are

>50
Q10.

Print the ArrayList in reverse order.*/
package com.kodewala.c.fw.day2;

import java.util.*;

public class Driver1 {

	public static void main(String[] args) {
		ArrayList<Integer> nums=new ArrayList<>();
		nums.add(20);
		nums.add(19);
		nums.add(18);
		nums.add(1);
		nums.add(29);
		nums.add(3);
		nums.add(20);
		nums.add(0);
		nums.add(11);
		nums.add(2);
		nums.add(17);
		nums.add(18);
		nums.add(24);
		nums.add(22);
		nums.add(21);
		nums.add(02);
		nums.add(31);
		nums.add(7);
		nums.add(2003);
		nums.add(2911);
		
		
		for(int i=0;i<nums.size();i++)
		{
			System.out.println(nums.get(i));
		}
		
	System.out.println();
	
	for(Integer element:nums)
	{
		System.out.println(element);
	}
	
	System.out.println();
	
	Iterator<Integer> itr= nums.iterator();
	while(itr.hasNext())
	{
		int n=itr.next();
		System.out.println(n);
		
	}
	System.out.println();
		System.out.println("Size:"+nums.size());
		System.out.println("First Element:"+nums.get(0));
		System.out.println("Last Element:"+nums.get(19));
		System.out.println();
        //Count:
		  // Even
		Iterator<Integer> itr1= nums.iterator();
		int count=0;
		System.out.println("Even elemets:");
		while(itr1.hasNext())
		{
			int n=itr1.next();
			if(n%2==0)
			{
				System.out.println(n);
				count++;
			
			}
		}
		System.out.println("Number of even elements are:"+count);
		System.out.println();
		    //Odd
		Iterator<Integer> itr2= nums.iterator();
		int counter1=0;
		System.out.println("Odd Elements:");
		while(itr2.hasNext())
		{
			int n=itr2.next();
			if(n%2!=0)
			{
				System.out.println(n);
				counter1++;
			
			}
		}
		System.out.println("Number of odd elements are:"+counter1);
		 System.out.println();  
		 
		//Sum and average:
		 Iterator<Integer> itr3= nums.iterator();
			int sum=0;
			
			while(itr3.hasNext())
			{
				int n=itr3.next();
				sum+=n;
			}
			System.out.println("Sum:"+sum);
			System.out.println("Average:"+sum/nums.size());
			
			//Maximum and Minimun
			Iterator<Integer> itr4= nums.iterator();
			int first=itr4.next();//First holds the first element of the ArrayList.
			int max=first;
			int min=first;
			
			while(itr4.hasNext())
			{
				int n=itr4.next();
                 if(n>max)
                 {
                	 max=n;
                 }
                 if(n<min)
                 {
                	min=n; 
                 }

			}
			System.out.println("Max Element:"+max);
			System.out.println("Min Element:"+min);
	
	//Print only numbers divisible by:-2,3,5
			Iterator<Integer> itr5= nums.iterator();
			
			System.out.println("Only numbers divisible by:-2,3,5 is:");
			while(itr5.hasNext())
			{
				int n=itr5.next();
                 if(n%2==0 && n%3==0 && n%5==0)
                 {
                	 System.out.println(n);
                 }
                 

			}

			//Print numbers between 20 and 50


			Iterator<Integer> itr6= nums.iterator();
			
			System.out.println("Numbers between 20 and 50 is:");
			while(itr6.hasNext())
			{
				int n=itr6.next();
                 if(n>20 && n<50)
                 {
                	 System.out.println(n);
                 }
                 

			}
	

     /*Replace all even numbers with:0
(Hint: This one cannot be done using Iterator alone. Think about why.)           
*/
	for(int i=0;i<nums.size();i++)
	{
		if(nums.get(i)%2==0)
		{
			nums.set(i, 0);
		}
	}
	System.out.println("Replaced all even numbers with ZERO:"+nums);
	
	
	/*Count how many numbers are>50*/
	Iterator<Integer> itr7= nums.iterator();
	int counter2=0;
	System.out.println("Numbers greater than 50:");
	while(itr7.hasNext())
	{
		int n=itr7.next();
		if(n>50)
		{
			System.out.println(n);
			counter2++;
		
		}
	}
	System.out.println("How many numbers are>50? "+counter2);
	
	
	//Print the ArrayList in reverse order.
		System.out.println("\nArrayList in reverse Order:");
		for(int i=nums.size()-1;i>=0;i--)
		{
			System.out.println(nums.get(i));
		}
	
	//Reverse an ArrayList.
	for(int i=0;i<nums.size()/2;i++)
	{
		int temp=nums.get(i);
		nums.set(i, nums.get(nums.size()-i-1));
		nums.set(nums.size()-i-1,temp);
	}
	System.out.println("\nReversed ArrayList: "+nums);
	
	
	
	
	}
	
	

}
