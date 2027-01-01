/*Q5: Employee Management System

Create class EmployeeManagement.

Requirements:

SIB:

Employee management system started

Static variable:

totalEmployees

IIB:

Increase employee counter.

Constructor should assign:

employeeName

employeeId

Constructor prints:

Employee added: <name>

Create 3 employees.

Print total employees.
 */
package com.constructorchaining.practise;

public class EmployeeManagement {
	String employeeName;
	String employeeID;
	
	static int totalEmployees;
static
{
	System.out.println("Employee management system started.....");
}
{
	totalEmployees++;
}
EmployeeManagement(String _employeeName,
String _employeeID)
{
	this.employeeName= _employeeName;
	this.employeeID=_employeeID;
	System.out.println("Employee added: "+employeeName);
}
	public static void main(String[] args) {
		EmployeeManagement employee1=new EmployeeManagement("Baliram Ram","BL001");
		EmployeeManagement employee2=new EmployeeManagement("Driver","Dl001MH");
		EmployeeManagement employee3=new EmployeeManagement("House Help","HLMH089");
		System.out.println("Total Employees: "+totalEmployees);
		

	}

}
