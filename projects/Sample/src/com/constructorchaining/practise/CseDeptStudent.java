/*1️. Constructor Chaining using this()

👉 Create a class Student with:

name

rollNo

marks

Requirements:

Default constructor → prints "Default Constructor"

One parameter constructor → initialize name

Three parameter constructor → initialize all values

Use constructor chaining properly.*/

package com.constructorchaining.practise;

class Thapar
{
	Thapar()
	{
		System.out.println("Parent Class Constructor.");
	}
}

public class CseDeptStudent extends Thapar {
	String name;
	int rollNo;
	double marks;
	CseDeptStudent()
	{
		// Java automatically adds super() in the first line of any constructor.
		System.out.println("Default Constructor.");
	}
	CseDeptStudent(String _name)
	{
		this();//calling 0 Parameter Constructor or Default Constructor.
		this.name=_name;
	}
	CseDeptStudent(String _name,int _rollNo,double _marks)
	{
		this(_name);//Calling One parameter Constructor.
		this.name=_name;
		this.rollNo=_rollNo;
		this.marks=_marks;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		CseDeptStudent student1=new CseDeptStudent("Ritesh Birajdar");
		System.out.println("Name of Student 1 is :-  "+student1.name);
		CseDeptStudent student2=new CseDeptStudent("Aman Aayush",102297019,85.75);
		System.out.println("\nName of Student 2 is :-"+student2.name+
				             ",Roll Number :- "+student2.rollNo+
				             ",Marks Obtained:- "+student2.marks);
		
		
	}

}
