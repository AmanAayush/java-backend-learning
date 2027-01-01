package com.kodewala.collection.fw.Day1.arraylist;
import java.util.*;
public class RotateArrayListByOnePosition {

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
			System.out.println("Elements Before Rotating:"+nums);	
               
		 int temp=nums.get(nums.size()-1);
		 for(int i=nums.size()-1;i>0;i--)
		 {
			 nums.set(i, nums.get(i-1));
		 }
		 nums.set(0, temp);
		 System.out.println("Elements After Rotating:"    +nums);
	}

}
