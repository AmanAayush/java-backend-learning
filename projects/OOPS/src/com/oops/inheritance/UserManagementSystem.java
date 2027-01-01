/*Create a User parent class with name and email fields,and inherit it in AdminUser and CustomerUser.
 * Explore acecess modifiers and how they impact inheritance.*/
package com.oops.inheritance;

class User
{
	 String name;
	 String email;
	public User(String name,String email)
	{
		this.name=name;
		this.email=email;
	}
	public void display()
	{
		System.out.println("Printing name and Emails of different types of  Users.");
	}
}
class AdminUser extends User
{
	public AdminUser(String name,
	String email)
	{
		super(name,email);
	}
	@Override
	public void display()
	{
		System.out.println("----User 1----");
		System.out.println("Name: "+name+",Email id: "+email);
		System.out.println();
	}
}

class CustomerUser extends User
{
	public CustomerUser(String name,
			String email)
			{
				super(name,email);
	        }
	@Override
	public void display()
	{
		System.out.println("----User 2----");
		System.out.println("Name: "+name+",Email id: "+email);
	}
}

public class UserManagementSystem {

	public static void main(String[] args) {
				
User user1=new AdminUser("Aman Aayush","aaayush50_be22@thapar.edu");
User user2=new CustomerUser("Gaytri Aman Aayush","ggaytri50_be22@thapar.edu");
user1.display();
user2.display();


	}

}
