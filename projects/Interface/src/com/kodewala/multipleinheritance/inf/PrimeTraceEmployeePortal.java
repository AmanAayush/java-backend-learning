/*4. Employee Portal

Create interfaces:

ILogin
IAttendance
Requirements
ILogin

Method:

login()
IAttendance

Method:

markAttendance()
Employee class

Implement both interfaces.

Bonus

Add:

static final variable
default method (Java 8)

inside interface.*/
package com.kodewala.multipleinheritance.inf;
interface ILogin
{
	String COMPANY_NAME="PrimeTrace";
	void login();
}
interface IAttendance
{
	void markAttendance();
}
class Employee implements ILogin,IAttendance
{
	String empName;
	//String empID;
	Employee(String empName)
	{
		this.empName=empName;
		//this.empID=empID;
	}
	public void login()
	{
		System.out.println("Welcome to "+COMPANY_NAME);
		System.out.println(empName+" Logged in Successfully.");
	}
	public void markAttendance()
	{
		System.out.println(empName+" Your Attendance marked Successfully.");
	}
}
public class PrimeTraceEmployeePortal {

	public static void main(String[] args) {
		Employee emp1=new Employee("Aman Aayush");
		emp1.login();
		//IAttendance emp1=new Employee("Aman Aayush");
		emp1.markAttendance();

	}

}
