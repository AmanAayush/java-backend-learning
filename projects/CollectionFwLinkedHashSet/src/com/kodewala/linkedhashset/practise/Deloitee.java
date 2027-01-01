/*Challenge 3

Create a LinkedHashSet of custom Employee objects. Override equals() and hashCode() and prevent duplicate employees based on employee ID.

Apply your HashSet knowledge to LinkedHashSet.*/
package com.kodewala.linkedhashset.practise;

import java.util.LinkedHashSet;

class Employee
{
	String name;
	int empID;
	public Employee(String name,int empID) 
	{
		this.name=name;
		this.empID=empID;
	}
	
	
	public String toString()
	{
		return "Employee Name: " +name+ "\nEmployee ID:"+empID;
	}
	@Override
	public int hashCode() 
	{
		return this.empID;
	}
	@Override
	public boolean equals(Object obj) 
	{
		if(this==obj)
			return true;
		if(obj==null)
			return false;
		if(getClass()!=obj.getClass())
			return false;
		Employee emp=(Employee) obj;
		return this.empID==emp.empID;
	}
	
}
public class Deloitee {

	public static void main(String[] args) {
		LinkedHashSet<Employee> set=new LinkedHashSet<>();
		set.add(new Employee("Shree Krishna Singla", 311));
		set.add(new Employee("Shree Krishna Singla", 312));
		set.add(new Employee("Rajveer Singh", 312));
		
		System.out.println(set);
		
		

	}

}
