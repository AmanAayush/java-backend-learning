package com.collectionfw.day3.equalmethod.hashcodemethod;

class Employee
{
	String empName;
	String empId;
	
	Employee(String empName,
	String empId)
	{
		this.empName=empName;
		this.empId=empId;
	}
	@Override
	public boolean equals(Object obj)
	{
		//Downcasting
		Employee emp2=(Employee) obj;
		
		return this.empName.equals(emp2.empName) && this.empId.equals(emp2.empId);
	}
}
public class EqualMethodInsideObjectClass {

	public static void main(String[] args) {
		
Employee emp1=new Employee("Aman Aayush","Ama0302");
Employee emp2=new Employee("Rudresh Hj","RHJ0906");
System.out.println(emp1==emp2)
;
System.out.println(emp1.equals(emp2));
	}

}
