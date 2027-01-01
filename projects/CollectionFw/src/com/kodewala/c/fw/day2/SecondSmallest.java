package com.kodewala.c.fw.day2;
import java.util.*;
public class SecondSmallest {
	public static void main(String[] args) {
		ArrayList<Integer> nums=new ArrayList<>();
		nums.add(20);
		nums.add(7);
		nums.add(18);
		nums.add(11);
		nums.add(29);
		nums.add(3);
		nums.add(20);
		nums.add(3);
		nums.add(11);
		nums.add(5);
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
		
		Iterator<Integer> itr=nums.iterator();
		int smallest=Integer.MAX_VALUE;
				int secondSmallest=Integer.MAX_VALUE;
				while(itr.hasNext())
				{
					int n=itr.next();
					if(n < smallest)
					{
						secondSmallest=smallest;
						smallest=n;
					}
					else if(n>smallest && n < secondSmallest)
					{
						secondSmallest=n;
					}
				}
				System.out.println("Smallest:"+smallest);
				System.out.println("Second Smallest:"+secondSmallest);
	}

}
