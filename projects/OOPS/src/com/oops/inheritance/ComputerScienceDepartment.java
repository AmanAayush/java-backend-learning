package com.oops.inheritance;
//Single Inheritance.
class Thapar
{
	int admissionFees=239000;
	public void doAdmission()
	{
		System.out.println("NOTICE:Admission open for 2026 Batch...");
	}
}

public class ComputerScienceDepartment extends Thapar {

	public static void main(String[] args) {
		 ComputerScienceDepartment cse1=new  ComputerScienceDepartment();
		 cse1.doAdmission();
		 System.out.println("Admission fess for 1st sem is :₹"+cse1.admissionFees);
		
	}

}
