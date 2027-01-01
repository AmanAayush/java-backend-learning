/*Create HashSet with capacity 64,or above for your program to have 
 hash Collisison for more than 8 times for a particular bucket number.
 Observe the treeify feature.*/
package com.collectionfw.hashset.day1;

import java.util.*;
class Employee
{
	String name;
	int empId;
	public Employee(String name,
	int empId)
	{
		this.name=name;
		this.empId=empId;
	}
	
	
	/*We are explictely giving same hashCode for all the objects inside Employee
	class through Hard code.*/
	@Override
	public int hashCode()
	{
		return 102283049;
	}
	@Override
	public boolean equals(Object obj)
	{
		Employee emp =(Employee) obj;
		return this.name.equals(emp.name) && this.empId==emp.empId;
	}
}
public class Driver2 {

	public static void main(String[] args) {
		HashSet<Employee> set = new HashSet<>(64);
		set.add(new Employee("Rudresh HJ", 9060));
		set.add(new Employee("Aman Aayush", 329));
		set.add(new Employee("Gaytri Khattar", 2903));
		set.add(new Employee("Keshav", 1210));
		set.add(new Employee("Deepak", 4412));
		set.add(new Employee("Shantanu", 1983));
		set.add(new Employee("Ramesh", 1252));
		set.add(new Employee("Pankaj", 6016));
		set.add(new Employee("Veena Amrit", 1711));
		System.out.println(set);
		
		

	}

}
