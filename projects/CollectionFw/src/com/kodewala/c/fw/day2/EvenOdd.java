package com.kodewala.c.fw.day2;
import java.util.*;
public class EvenOdd 
{
	public static void main(String[] args) {
		ArrayList<Integer> nums=new ArrayList<>();
		nums.add(20);
		nums.add(20);
		nums.add(20);
		nums.add(20);
		nums.add(20);
		nums.add(3);
		nums.add(20);
		nums.add(0);
		nums.add(11);
		nums.add(20);
		nums.add(17);
		nums.add(18);
		nums.add(1);
		
		Iterator<Integer> itr=nums.iterator();
		while(itr.hasNext())
		{
			int n= itr.next();
			if(n%2==0)
			{
				System.out.println(n+" is a Even number.");
			}
			else
			{
				System.out.println(n+" is a Odd Number.");
			}
		}

	}

}
