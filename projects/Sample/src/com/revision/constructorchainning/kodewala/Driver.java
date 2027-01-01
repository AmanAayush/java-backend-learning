package com.revision.constructorchainning.kodewala;

class Database
{
	String dbName,user,password;
	 Database() 
	 {
		this("mydb","Tiet webkiosk","tiet@2022");
		
	}
	 Database(String dbName,String user,String password)
	 {
		 this.dbName=dbName;
		 this.user=user;
		 this.password=password;
		 connect();
	 }
	 public void connect()
	 {
		 System.out.println("Connecting to DB: "+ dbName + " as " +user) ;
	 }
	
}

public class Driver {

	public static void main(String[] args) {
		
Database db1=new Database();
Database db2=new Database("testdb","admin","admin@123");

}

}
