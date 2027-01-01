/*Challenge 2 — Duplicate detection

Create an Employee class with:
- employeeId
- employeeName
Requirements:
- Sort employees by employeeId.
- Insert two employees having the same employeeId but different names.
- Observe whether both are stored.*/
package com.kodewala.collectionfw.treeset;

import java.util.Iterator;
import java.util.TreeSet;

class Employee implements Comparable<Employee>
{

	int employeeId;
	 String employeeName;
	 
	 Employee(int employeeId,String employeeName)
	 {
		 this.employeeId=employeeId;
		 this.employeeName=employeeName;
	 }
	 /*1. Fix the Primitive int Comparison.

	 Primitives like int do not have methods. 
	 To compare int values in compareTo(), use Integer.compare():*/
	@Override
	public int compareTo(Employee o) {
		
		return Integer.compare(this.employeeId,o.employeeId);
	}
	
	@Override
	public String toString()
	{
		return "Employee Name: "+employeeName+",ID: "+employeeId;
	}
	
}
public class DuplicateDetection {

	public static void main(String[] args) {
		TreeSet<Employee> set=new TreeSet<Employee>();
		set.add(new Employee(101, "Aarav Sharma"));
		set.add(new Employee(102, "Priya Nair"));
		set.add(new Employee(101, "Rohan Kulkarni"));
		set.add(new Employee(104, "Sneha Reddy"));
		set.add(new Employee(105, "Vikram Iyer"));
		 Iterator<Employee> itr = set.iterator();
         while(itr.hasNext())
         {
System.out.println(itr.next());
         }

	}

}
