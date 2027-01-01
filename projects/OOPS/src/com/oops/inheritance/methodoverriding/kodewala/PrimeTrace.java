/*Implement Employee class and inherit it into Manager and Developer,overriding a
 * calculateSalary() method.*/

package com.oops.inheritance.methodoverriding.kodewala;
class Employee
{
	double stdSalary;
	Employee(double stdSalary)
	{
		this.stdSalary=stdSalary;
	}

	public void calculateSalary()
	{
		System.out.println("Standard Salary : "+stdSalary);
	}
}
class Manager extends Employee
{
	double overTime;
	Manager(double stdSalary,double overTime)
	{
		super(stdSalary);
		this.overTime=overTime;
	}
	@Override
	public void calculateSalary()
	{
		double managerSalary=stdSalary+overTime;
		System.out.println("Manager Salary : "+managerSalary);
	}
}
class Developer extends Employee
{
	double overDuty;
	Developer(double stdSalary,double overDuty)
	{
		super(stdSalary);
		this.overDuty=overDuty;
	}
	@Override
	public void calculateSalary()
	{
		double devSalary=stdSalary+overDuty;
		System.out.println("Developer Salary : "+devSalary);
	}
}
public class PrimeTrace {

	public static void main(String[] args) {
		Developer dev1=new Developer(100000,20000);
		Manager mgr=new Manager(60000,10000);
		
		dev1.calculateSalary();
		mgr.calculateSalary();

	}

}
