package com.kodewala.collection.fw.iterator;

import java.util.ArrayList;

public class ReverseAnArray {

	public static void main(String[] args) {
		ArrayList<Integer> nums=new ArrayList<>();
		nums.add(10);
		nums.add(20);
		nums.add(30);
		nums.add(40);
		nums.add(50);
		System.out.println("ArrayList :"+nums);
		for(int i=0;i<nums.size()/2;i++)
		{
			int temp=nums.get(i);
			nums.set(i,nums.get(nums.size()-1-i));
			nums.set(nums.size()-1-i,temp);
		}
		System.out.println("ArrayList after Reverse:"+nums);
			
		
				 
		

	}

}
