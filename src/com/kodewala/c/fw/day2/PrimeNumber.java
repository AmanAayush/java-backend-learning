package com.kodewala.c.fw.day2;

import java.util.ArrayList;
import java.util.Iterator;

public class PrimeNumber {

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
			int n=itr.next();
			int count=0;
			
			for(int i=1;i<=n;i++)
			{
				if(n%i==0)
				{
					count++;
				}
			}
			if(count==2)
			{
				System.out.println(n+"  is a Prime Number.");
			}
			else
			{
				System.out.println(n+" is not a Prime Number.");
			}
		}
		
	}

}
