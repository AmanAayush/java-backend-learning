/*Company Hierarchy:
 Employee->SoftwareEnginner->SeniorSoftwareEngineer(Multi Level inheritance)*/
package com.oops.inheritance;

class EmployeeHomeWork
{
	String companyName;
	
	EmployeeHomeWork(String companyName)
	{
		this.companyName=companyName;
		
	}
	public void show()
	{
		System.out.println("Every Engineer is an Employee in this "+companyName+"comapny.");
	}
	
}
class SoftwareEnginner extends EmployeeHomeWork
{
	String empName;
	String empID;
	SoftwareEnginner(String companyName,String empName,
	String empID)
	{
		super(companyName);
		this.empName=empName;
		this.empID=empID;
	}
	@Override
	public void show()
	{
		System.out.println("----Inside SoftwareEnginner class----");
		System.out.println("Employee Name: "+empName+"& Employee ID: "+empID);
	}
}
class SeniorSoftwareEngineer extends SoftwareEnginner
{
	SeniorSoftwareEngineer(String companyName,String empName,
			String empID)
	{
		super(companyName,empName,empID);
	}
	@Override
	public void show()
	{
		System.out.println("----Inside SeniorSoftwareEnginner class----");
		System.out.println("Employee Name: "+empName+"& Employee ID: "+empID);
	}
}

public class CompanyHierarchy {

	public static void main(String[] args) 
	{
		EmployeeHomeWork emp1=new SoftwareEnginner("Prime Trace","Rudresh HJ","PT001RHJ");
		
		SoftwareEnginner emp2=new  SeniorSoftwareEngineer("GlobalLogic","Rahul Kumar","RK0034");
		
		EmployeeHomeWork emp3=new SeniorSoftwareEngineer("Taylor & Swift","Vinay HJ","TYSV2341");
		
		emp1.show();
		System.out.println();
		emp2.show();
		System.out.println();
		emp3.show();
		System.out.println();
		
	}

}
