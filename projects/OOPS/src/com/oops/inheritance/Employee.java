/*🧪 Practice Question: Employee Management System 👨‍💼
📌 Problem Statement

Create a system to represent different types of employees in a company.

🧱 Step 1: Parent Class → Employee

Create a class Employee with:

🔹 Variables:
String name
int id
🔹 Method:
work() → prints
"Employee is working..."
👨‍💻 Step 2: Child Class 1 → Developer

👉 Inherits from Employee

🔹 Method:
writeCode() → prints
"Developer is writing code"
📊 Step 3: Child Class 2 → Manager

👉 Inherits from Employee

🔹 Method:
manageTeam() → prints
"Manager is managing the team"
🧪 Step 4: Main Method

Create objects:

Developer dev = new Developer();
Manager mgr = new Manager();

Call methods:

dev.work();
dev.writeCode();

mgr.work();
mgr.manageTeam();
🎯 Expected Output
Employee is working...
Developer is writing code
Employee is working...
Manager is managing the team
🧠 What You Will Learn

✔ Single inheritance (1 parent → multiple children)
✔ Code reuse
✔ Real-world structure*/

//Hierarichal Inheritance
package com.oops.inheritance;

public class Employee 
{
	String name;
	int id;
	
	public Employee(String name,int id)
	{
		this.name=name;
		this.id=id;
	}
	

	public void doWork()
	{
		System.out.println("Employees are Working....");
	}
	
}
