package com.classcastexception.kodewala;

class Employee
{
	public void doTask()
	{
		System.out.println("Employee.doTask()");
	}
}
class Manager extends Employee
{
	public void doTask()
	{
		System.out.println("Manager.doTask()");
	}
}
public class Company {

	public static void main(String[] args) {
		
/*Manager emp = (Manager)new Employee();
emp.doTask();//Exception in thread "main" java.lang.ClassCastException: class 
            //-com.classcastexception.kodewala.Employee cannot be cast to class 
           //-com.classcastexception.kodewala.Manager (com.classcastexception.kodewala.Employee 
          //-and com.classcastexception.kodewala.Manager are in unnamed module of loader 'app')
	     //-at com.classcastexception.kodewala.Company.main(Company.java:21)*/

Employee manager =new Manager();// Auto Upcasting.

Manager mgr=(Manager) manager;//This is way we do Valid Downcasting.

manager.doTask();
System.out.println();
mgr.doTask();
	}

}
