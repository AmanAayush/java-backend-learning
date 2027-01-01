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
package com.oops.inheritance;

public class Manager extends Employee {
	
	public Manager(String name,int id)
	{
		super(name,id);
	}
	public void manageTeam()
	{
		System.out.println("Manager is managing the team.");
	}

	public static void main(String[] args) {
		Developer dev=new Developer("Gaytri",102297019);
		Manager mgr=new Manager("Aman Aayush",102283049);
		
		dev.doWork();
		dev.writeCode();
		
		
		mgr.doWork();
		mgr.manageTeam();
		
	}

}
