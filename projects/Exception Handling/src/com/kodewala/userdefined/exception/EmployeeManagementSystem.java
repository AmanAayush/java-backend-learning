/*6. Employee Management System
Scenario

HR adds an employee.

Custom Exception
DuplicateEmployeeException
Condition

Employee ID already exists.

Example
EMP101
Output
Employee Already Exists.*/
package com.kodewala.userdefined.exception;
class DuplicateEmployeeException extends Exception
{
	String message;
	DuplicateEmployeeException(String message)
	{
		super(message);
	}
}
public class EmployeeManagementSystem {

	String empId="EMP101";
	
	public void addEmp(String newUserId) throws DuplicateEmployeeException
	{
		if(newUserId.equals(empId))
		{
			throw new DuplicateEmployeeException("Employee Already Exist.");
		}
		else
		{
			System.out.println("New Employee Successfully added. ");
		}
	}
	
	public static void main(String[] args) 
	{
		EmployeeManagementSystem employee =new EmployeeManagementSystem();
		
try
{
	employee.addEmp("EMP101");
}
catch(DuplicateEmployeeException e)
{
	System.err.println(e.getMessage());
}
	}

}
