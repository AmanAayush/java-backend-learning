//WAP and compare two Employee Objects.

package com.collectionfw.day3.equalmethod.hashcodemethod;

class EmployeeDetails
{
	String empName;
	String empId;
	
	EmployeeDetails(String empName,
	String empId)
	{
		this.empName=empName;
		this.empId=empId;
	}
	@Override
	public boolean equals(Object obj)
	{
		//Downcasting
		EmployeeDetails emp2=(EmployeeDetails) obj;
		
		return this.empName.equals(emp2.empName) && this.empId.equals(emp2.empId);
	}
}
public class Driver {

	public static void main(String[] args) {
		EmployeeDetails emp1=new EmployeeDetails("Rudresh HJ","RHJ0906");
		EmployeeDetails emp2=new EmployeeDetails("Rudresh HJ","RHJ0906");
		System.out.println(emp1==emp2);//Compares the object address
		System.out.println(emp1.equals(emp2));// Because of equals();internal configuration by default:- it returns Obj refernce.  
		

	}

}
