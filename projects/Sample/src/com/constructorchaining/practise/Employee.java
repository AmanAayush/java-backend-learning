/*
2️⃣ Constructor Chaining using super()

👉 Create:

Parent class Person

Child class Employee

Requirements:

Person constructor → initialize name & age

Employee constructor → initialize salary

Use super() to call parent constructor

Print all details.
*/

package com.constructorchaining.practise;
class Person
{
	String name;
	int age;
	Person(String _name,int _age)
	{
		this();
		this.name=_name;
		this.age=_age;
		
	}
	Person()
	{
		System.out.println("Default Parent Constructor.");
	}
}

public class Employee extends Person{
	int salary;
	
	Employee(String _name,int _age,int _salary)
	{
		super(_name,_age);
		System.out.println("\n----Inside Constructor----");
		this.salary=_salary;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee emp1 = new Employee("Aman Aayush",25, 1250000);
		System.out.println("-----Employee 1 Details-----");
		System.out.println("Name : "+emp1.name+
				           ",Age: "+emp1.age+
				           ",Salary in LPA: "+emp1.salary);
		
		Employee emp2= new Employee("Gaytri Aman Aayush",23,2200000);
		System.out.println("\n-----Employee 2 Details-----");
		System.out.println("Name : "+emp2.name+
		           ",Age: "+emp2.age+
		           ",Salary in LPA: "+emp2.salary);		

	}

}
