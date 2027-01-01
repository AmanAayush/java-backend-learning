package com.kodewala.c.fw.day2;
import java.util.*;
public class CountFrequencyOfNumber {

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
		
		for(int i=0;i<nums.size();i++)
		{
			int count=1;
			for(int j=i+1;j<nums.size();j++)
			{
			
			if(nums.get(i).equals(nums.get(j)))
			{
				nums.remove(j);
				count++;
				j--;
			}
			}
			System.out.println(nums.get(i)+"-->"+count+" times.");
		}
		
		
	}

}
