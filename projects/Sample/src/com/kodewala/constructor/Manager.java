package com.kodewala.constructor;
class Worker
{
	String name;
	Worker(String name)
	{
		this.name=name;
		System.out.println(name+" is an Employee/Worker.");
	}
	
}

public class Manager extends Worker {
String department;
Manager(String department)
{
	super("Rudresh HJ");
	this.department=department;
	System.out.println(name+" is a "+department+".");
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Manager m=new Manager("Content Manager,Kannada @ Primetrace");
	}

}
