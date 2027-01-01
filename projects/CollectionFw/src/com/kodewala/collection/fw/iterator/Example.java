package com.kodewala.collection.fw.iterator;
import java.util.*;
public class Example {

	public static void main(String[] args) {
		ArrayList<Integer> nums = new ArrayList<>();

		nums.add(10);
		nums.add(20);
		nums.add(30);
		nums.add(40);

		Iterator<Integer> itr = nums.iterator();

		while (itr.hasNext()) {
		    int n = itr.next();

		    if (n > 20) {
		        itr.remove();
		    }
		}

		System.out.println(nums);
		System.out.println();
		
		System.out.println(itr.getClass().getName());
	}

}
