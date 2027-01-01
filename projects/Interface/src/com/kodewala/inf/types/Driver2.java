package com.kodewala.inf.types;

class Student implements Cloneable
{
	String name;
	int id;
	Student(String name,
	int id)
	{
		this.name=name;
		this.id=id;
	}
	public Object clone() throws CloneNotSupportedException
	
	{
		return super.clone();
	}
}
public class Driver2 {

	public static void main(String[] args) throws CloneNotSupportedException 
	{
		Student s1=new Student("Abram",101);
		Student s2=(Student) s1.clone();// Object Clone
		System.out.println(s1.name+","+s1.id);
		System.out.println(s2.name+","+s2.id);
	}

}
