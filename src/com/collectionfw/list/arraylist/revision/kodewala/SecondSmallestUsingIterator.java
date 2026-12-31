package com.collectionfw.list.arraylist.revision.kodewala;

import java.util.ArrayList;
import java.util.Iterator;

public class SecondSmallestUsingIterator {

	public static void main(String[] args) {
		ArrayList<Integer> nums= new ArrayList<Integer>();
		nums.add(4);
		nums.add(40);
		nums.add(7);
		nums.add(22);
		nums.add(8);
		Iterator<Integer> itr= nums.iterator();
		int smallest=Integer.MAX_VALUE;
		int secondSmallest=Integer.MIN_VALUE;
		while(itr.hasNext())
		{
			int n= itr.next();
			if(n<smallest)
			{
				secondSmallest=smallest;
				smallest=n;
			}
			else if(n>smallest && n<secondSmallest)
			{
				secondSmallest=n;
			}
		}
		System.out.println(smallest);
		System.out.println(secondSmallest);
		

	}

}
