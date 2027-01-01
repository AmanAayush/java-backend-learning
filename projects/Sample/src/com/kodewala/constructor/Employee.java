/*Create a company class with a constructor that initializes the company name.Create an Employee class 
 * -that inherits from Company and uses super() to initialize the company name and also stores the 
 * -employee details. */
package com.kodewala.constructor;

class Company
{
	String companyName;
	 Company(String companyName)
	{
		this.companyName=companyName;
	}


}
public class Employee extends Company
{
	String employeeName;
	String designation;
	String employeeId;
	
	Employee(String employeeName,String designation,String employeeId)
	{
		super("PrimeTrace,Bengaluru,India");
		this.employeeName=employeeName;
		this.designation=designation;
		this.employeeId=employeeId;
	}
	public void display()
	    {
	        System.out.println("Company: " + companyName);
	        System.out.println("Name: Mr. " + employeeName);
	        System.out.println("Designation: " + designation);
	        System.out.println("Employee ID: " + employeeId);
	        System.out.println();
	    }
	

	public static void main(String[] args) 
	{
		Employee emp1=new Employee("Rudresh HJ","Content Manager-Kannada @ PrimeTrace","RDHJ-0023");
		Employee emp2=new Employee("Aman Aayush","Java Back-End Developer","AM-0302");
		/*System.out.println("Name:Mr. "+emp1.employeeName+
				",Designation: "+emp1.designation+
				",Employee ID: "+emp1.employeeid);
		System.out.println("\nName:Mr. "+emp2.employeeName+
				",Designation: "+emp2.designation+
				",Employee ID: "+emp2.employeeid);*/
		emp1.display();
		
		emp2.display();
	}

}
