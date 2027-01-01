/*What is the Output ?*/

package com.oops.polymorphism.kodewala;
 class Employee
 {
	public void doTask()
	 {
		 System.out.println("Employee.doTask()");
	 }
 }
 
 class Manager extends Employee
 {
	 @Override
	 public void doTask()
	 {
		 System.out.println("Manager.doTask()");
	 }
 }

public class ClassTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Employee mgr=new Manager();
mgr.doTask();
	}

}
