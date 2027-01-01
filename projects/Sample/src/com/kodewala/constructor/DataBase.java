package com.kodewala.constructor;

public class DataBase {
	
	String dbName,user,password;
	DataBase()
	{
		this("My DataBase","Admin","admin123");
	}
	DataBase(String dbName,String user,String password)
	{
		this.dbName=dbName;
		this.user=user;
		this.password=password;
		display();
	}
	public void display()
	{
		System.out.println("Data Base Name: "+dbName);
		System.out.println("User: "+user);
		System.out.println("Password: "+password);
		System.out.println();
	}

	public static void main(String[] args) {
		
		DataBase db1=new DataBase();
		DataBase db2=new DataBase("Hostel A","Warden","warden098");
		DataBase db3=new DataBase("Hostel B","Care Taker","caretaker@123");
		
		
	}

}
