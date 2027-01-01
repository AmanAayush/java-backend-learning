package com.constructorchaining.practise;

class Human extends Object /* In Java, every class directly or indirectly extends
  Object class;Java automatically adds ClassName extends Object.*/
{
   public Human (String name,String address)
         {
	   /*We don't need to write super() here because it will call Object class constructor 
	    * by default with the help of COMPILER because compiler will implicitely add super() here.
	    * */
	       this();
	        System.out.println("Second Line to Print:-Inside PARENT Constructor.");
	        System.out.println("Third Line to Print :-Abhay Dwivedi");
         }
    public Human()
         {
	System.out.println("First Line to PRINT on Console:-Default Constructor of HUMAN(Parent Class.)");
         }
}
public class Student extends Human
{
	String firstName;
	String lastName;
	public Student()
	{
		super();//this will call Human class constructor.
	}
Student(String _firstName)
{ 
	//firstName=_firstName;	
	this(_firstName,".");
}
Student(String _firstName,String _lastName)
{ 
	super("Kodewala","BTM Stage 1st");
	System.out.println("\n---------Inside Constructor of STUDENTS-----------");
	
	firstName=_firstName;
	lastName=_lastName;
}
	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
Student student1=new Student("Gaytri");
System.out.println("First Name of First Student is : "+student1.firstName);

Student student2=new Student("Aman","Aayush");
System.out.println("Full Name of Second Student is : "+student2.firstName+ " "  +student2.lastName);
	}

}
