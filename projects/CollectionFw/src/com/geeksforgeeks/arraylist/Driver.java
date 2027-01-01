/*Given a ArrayList of N elements and a integer Q defining the type of query

Q = 1 includes two integers p and r. Which means insert the value r at index p in the 
ArrayList and print the whole updated ArrayList.
Example 1:

Input:
N = 5, Q = 1 
A[] = {1, 4, 5, 9, 3} 
Query[] = {2, 6} 
Output: 
1 4 6 5 9 3 
Explanation: 
p=Query[0]=2 
r=Query[1]=6 
After inserting the element 
r=6 at index p=2 ,the updated 
arraylist ={1,4,6,5,9,3}*/
package com.geeksforgeeks.arraylist;
import java.util.*;
public class Driver {

	public static void main(String[] args) {
		ArrayList<Integer> nums=new ArrayList<>();
		nums.add(1);
		nums.add(4);
		nums.add(5);
		nums.add(9);
		nums.add(3);
		nums.add(0);
		for(int i=nums.size()-1;i>2;i--)
		{
			nums.set(i, nums.get(i-1));
		}
		nums.set(2, 6);
		System.out.println(nums);
		
	}

}
