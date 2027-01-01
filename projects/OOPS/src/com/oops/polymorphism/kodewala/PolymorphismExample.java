package com.oops.polymorphism.kodewala;
class Person
{
	public void showRole()
	
	{
		System.out.println("Person Role config....");
	}
}

class Student extends Person
{
	@Override
public void showRole()
	
	{
		System.out.println("I am a student.I study and attend classes.");
	}
}

class Boyfriend extends Person
{
	@Override
	public void showRole()
		
		{
			System.out.println("I am a Boyfriend.I spend time with my Partner.");
		}
}
public class PolymorphismExample {

	public static void main(String[] args) {
		Person student =new Student();//Upcasting
		Person boyfriend =new Boyfriend();//Upcasting
		student.showRole();//1.at compile time it will check wheather the method is available or not in Person class.
		                   //2.At runtime JVM determines to execute the overridden method of cuurent object Type.
		
		System.out.println();
		boyfriend.showRole();
		
	}

}
