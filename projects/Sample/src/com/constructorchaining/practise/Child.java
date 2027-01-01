/*3️⃣ Multi-Level Constructor Chaining.

👉 Create 3 classes:

GrandParent

Parent

Child

Each class should have:

Default constructor

Parameterized constructor

👉 Show how constructor chaining works in multilevel inheritance.*/


package com.constructorchaining.practise;
class GrandParent
{
	String name;
	int age;
	String address;
	
	GrandParent(String _name,int _age,String _address)
	{
		this();
		this.name=_name;
		this.age=_age;
		this.address=_address;
	}
	GrandParent()
	{
		System.out.println("Default Grand Parent Constructor.");
	}
	
	
}
class Parent extends GrandParent
{
	String fathersName;
	String mothersName;
	Parent(String _fathersName,String _mothersName)
	{
		super("Pt.HariShankar Dwivedi",85,"Nawgawa,Ramnagar,Bihar-845103");
		this.fathersName=_fathersName;
		this.mothersName=_mothersName;
	}
	Parent()
	{
		System.out.println("Default Parent Constructor.");
	}
}
public class Child extends Parent
{
	String childName;
	int childAge;
	String schoolName;
	String className;
	int rollNo;
	Child()
	{
		System.out.println("Default child constructor.");
	}
	Child(String _childName,int _childAge,String _schoolName,String _className,int _rollNo)
	{
		super("Mr.Abhay Kishore Dwivedi","Mrs.Arpana Dwivedi");
		
		this.childName=_childName;
		this.childAge=_childAge;
		this.schoolName=_schoolName;
		this.className=_className;
		this.rollNo=_rollNo;
	}

	public static void main(String[] args) {
		Child child1=new Child("Aman Aayush",17,"Rajhans Public School,Ramnagar","10th 'B'",309);
		System.out.println("\n-----CHILD DETAILS-----");
		System.out.println("Child Name: "+child1.childName+
				           "\nChild Age: "+child1.childAge+
				           "\nSchool Name: "+child1.schoolName+
				           "\nClass: "+child1.className+
				           "\nRoll No.: "+child1.rollNo);
		
		System.out.println("\n-------PARENT DETAILS-----");
		System.out.println("Father's Name: "+child1.fathersName+
		           "\nMother's Name: "+child1.mothersName);
		
		System.out.println("\n-------GRANDPARENT DETAILS-----");
		System.out.println("GrandFather's Name: "+child1.name+
		           "\nGrandFather's Age: "+child1.age+
		           "\nGrandFather's Address: "+child1.address);
		
		
		// TODO Auto-generated method stub

	}

}
