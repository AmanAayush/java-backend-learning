/*🟢 Level 3 – ArrayList Logic Building
Q1. Count Positive, Negative and Zero

Input

10 -5 0 20 -3 0 8

Output

Positive = 3
Negative = 2
Zero = 2*/
package com.kodewala.collection.fw.iterator;
import java.util.*;
public class CountPositiveNegativeAndZero {
public static void main(String[] args) {
	ArrayList<Integer> integers=new ArrayList<>();
	integers.add(10);
	integers.add(-5);
	integers.add(0);
	integers.add(20);
	integers.add(-3);
	integers.add(0);
	integers.add(8);
	
	Iterator<Integer> itr =integers.iterator();
	int count=0;
	while(itr.hasNext())
	{
		int element=itr.next();
		if(element>0)
		{
			count++;
		}
	}
	System.out.println("Positive:"+count);
	
	int count1=0;
	Iterator<Integer> itr1 =integers.iterator();
	
	while(itr1.hasNext())
	{
		int element=itr1.next();
		if(element<0)
		{
			count1++;
		}
	}
	System.out.println("\nNegative:"+count1);
	
	int count2=0;
	Iterator<Integer> itr2 =integers.iterator();
	
	while(itr2.hasNext())
	{
		int element=itr2.next();
		if(element==0)
		{
			count2++;
		}
	}
	System.out.println("\nZero:"+count2);
}
}
	


