/*1️⃣ Student Attendance Scanner (Using continue)
Scenario

A school system scans a list of student names. Some entries may be null due to missing records.

Requirements

Array example:

Rahul
Aman
null
Priya
Riya
null
Karan

Program should:

Loop through the array.

Print Scanning student record...

If student name is null

Print Missing student record...

Skip it using continue.

Otherwise print:

Student Found: Rahul*/
package com.practise.switchexamples;

public class ClassTenthRecord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String[] studentRecord= {"Rahul","Aman",null,"Priya","Riya",null,"Karan"};
for (int i =0;i<studentRecord.length;i++)
{
	System.out.println("Scanning student Record "+i+" times.");
	String currentStudent=studentRecord[i];
	if(currentStudent==null)
	{
		System.out.println("Missing Student Record Found....");
		continue;
	}
	
}
	}

}
