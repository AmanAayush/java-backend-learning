/*4. Coding and debugging questions

These are particularly relevant for Java backend interviews.

Question 1: Create an Employee class whose objects all return the same hardcoded hash code. Insert 10 different employees into a HashSet. Explain what happens internally.
Ans:Because we hard coded the hash Code for all elements , all elements stored at particular Bucket number which is 14 as in Connected nodes.
Question 2: Override hashCode() but not equals(). Will two different objects with the same hash code be considered duplicates?

Question 3: Override equals() but not hashCode(). What problems can occur when inserting logically equal objects into a HashSet?

Question 4: How would you verify that multiple objects are colliding into the same bucket?

Question 5: While debugging, you see a HashMap table of capacity 64 and a tree node in one bucket. Explain how it got there.

Question 6: If the number of elements in a treeified bucket decreases, can it turn back into a linked list?*/
package com.collectionfw.hashset.day1;

import java.util.HashSet;

class AmadeusEmployee
{
	String empName;
	int empId;
	public AmadeusEmployee(String empName,int empId) 
	{
		this.empId=empId;
		this.empName=empName;
	}
	@Override
	public int hashCode() 
	{
		return 224397;
	}
	/*@Override
	public boolean equals(Object obj) 
	{
		AmadeusEmployee emp=(AmadeusEmployee) obj;
		return this.empId==emp.empId && this.empName.equals(emp.empName);
	}*/
	
	
}
public class TestClassDriver {

	public static void main(String[] args) {
		HashSet<AmadeusEmployee> set =new HashSet<>();
		set.add(new AmadeusEmployee("Navya Bagga", 2506));
		set.add(new AmadeusEmployee("Ayush Kumar", 1106));
		set.add(new AmadeusEmployee("Aman Aayush", 2003));
		set.add(new AmadeusEmployee("Gaytri", 2911));
		set.add(new AmadeusEmployee("Keshav", 1210));
		set.add(new AmadeusEmployee("Shantanu", 2506));
		set.add(new AmadeusEmployee("Deepak Yadav", 102283022));
		set.add(new AmadeusEmployee("Atul Shah Singh", 102283051));
		set.add(new AmadeusEmployee("Gurnaaz Singh", 102283011));
		set.add(new AmadeusEmployee("Jaskirat Singh", 351));
		System.out.println(set);

	}

}
