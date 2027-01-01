/*WAP to find the -ve marks from given array.*/
package com.practise.arrays;

public class Student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int studentMarks[]= {22,55,75,-85,55,33,85,74,73,-45,68,87,95,-2};
for (int i=0;i<studentMarks.length;i++)
{
	System.out.println("Executing loop for "+i+" time.");
	//int marks=studentMarks[i];
	if(studentMarks[i]<0)
	{
		System.out.println("\n-ve Marks found......at "+i+" index.");
		continue;
	}
}
	}
}
