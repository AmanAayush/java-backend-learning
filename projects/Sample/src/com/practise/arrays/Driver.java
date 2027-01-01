package com.practise.arrays;

import java.util.Arrays;

public class Driver {

	public static void main(String[] args) {
		int arr[]= {25,34,56,78,22,34,12,9,32,11,112,3213,100};
		Arrays.sort(arr);
		 int max=arr[0];
		for(int i=1;i<arr.length;i++)
		{
		 
			if(arr[i]>max)
			{
				max=arr[i];
				
			}
			
			
		}
		System.out.println("Biggest element is :"+max);
		
	}
	
	
}
