// Accessing the values of an array using Loop(iteeration).

package com.practise.arrays;

public class ArrayAccessUsingLoop {

	public static void main(String[] args) {
		int studentMarks[]= {77,52,88,92,45,12,36,45,77,33,99,82,83,45,77,711,72,45,59,23,77,58,41,23,56,89,74,47,52,51,4,1,56,55,52,98};	
		int length=studentMarks.length;
		System.out.println("Length of the (studentMarks[]) is : "+length);
	
		for(int i=0;i<studentMarks.length;i++)
		{
			
			System.out.println("\nStudent Marks["+ i +"] = "+studentMarks[i]);
		}
	}

}
