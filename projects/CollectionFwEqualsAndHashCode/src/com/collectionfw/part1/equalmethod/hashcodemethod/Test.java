/*Q9 — Which fields should participate? ⭐⭐⭐

Consider:

class PrimeTraceEmployee {

    int employeeId;
    String employeeName;
    double salary;

    PrimeTraceEmployee(int employeeId, String employeeName, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
    }
}

Company rule:

Two employees are considered the same employee if their employeeId is the same. Salary and name should NOT decide equality.

Write equals() according to this business rule.

Interview follow-up:

Why didn't you compare employeeName and salary?
Ans:-Because n numbers of employees can work in a company with same name and salary but their
-employeeID will always be unique like our Aadhar number.

This is an important real-world equals() question.*/
package com.collectionfw.part1.equalmethod.hashcodemethod;

class PrimeTraceEmployee {

    int employeeId;
    String employeeName;
    double salary;

    PrimeTraceEmployee(int employeeId, String employeeName, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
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
    	PrimeTraceEmployee emp=(PrimeTraceEmployee) obj;
    	return this.employeeId==emp.employeeId;
    }
}
public class Test {

	public static void main(String[] args) {
		
		PrimeTraceEmployee emp1=new PrimeTraceEmployee(0302, "Aman Aayush", 75000);
		PrimeTraceEmployee emp2=new PrimeTraceEmployee(0302, "Aman Aayush", 75000);
		
		System.out.println(emp1.equals(emp2));
	}

}
