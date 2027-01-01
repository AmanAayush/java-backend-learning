/*Marker Interface*/
package com.kodewala.inf.types;

/*interface MarkerInterface
{
	
}*/
class Account implements Cloneable
{
	public String name;
	Account(String name)
	{
		this.name=name;
	}
	@Override
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
}

public class Driver {

	public static void main(String[] args) throws CloneNotSupportedException 
	{
		
Account acc1=new Account("Shahrukh");
Account acc2=(Account)acc1.clone();
System.out.println(acc2.name);
	}

}
