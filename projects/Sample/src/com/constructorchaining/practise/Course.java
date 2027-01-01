/*6: Online Course Platform

Create class Course.

Requirements:

SIB:

Course platform configuration loaded

Static variable:

totalCourses

IIB:

Increase course counter.

Constructor should assign:

courseName

instructorName

Constructor prints:

Course created: <courseName> by <instructor>

Create 2 courses.

Print total courses.
 */
package com.constructorchaining.practise;

public class Course {
	String courseName;
	String instructorName;
	static int totalCourses;
	static 
	{
		System.out.println("Course platform configuration loaded.....");
	}
	{
		totalCourses++;
	}
Course(String _courseName,String _instructorName)
{
	this.courseName=_courseName;
	this.instructorName=_instructorName;
	System.out.println("Course created: "+courseName+" by "+instructorName);
}
	public static void main(String[] args) {
		System.out.println("\n");
		Course course1=new Course("Java Back-End Dev","Mr.Suresh Bishnoi");
		Course course2=new Course("Data Analyst","Dr.Tarunpreet Bhatia");
System.out.println("\nTotal Number of Course : "+totalCourses);
	}

}
